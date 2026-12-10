package in.mlrit.placement;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

@Component
class PasswordHasher {
 String hash(String password){
  try { byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt); byte[] out=derive(password,salt,120000);
   return "pbkdf2$120000$"+Base64.getEncoder().encodeToString(salt)+"$"+Base64.getEncoder().encodeToString(out);
  } catch(Exception e){throw new IllegalStateException(e);}
 }
 boolean matches(String password,String encoded){
  try {String[] p=encoded.split("\\$"); if(p.length!=4||!p[0].equals("pbkdf2"))return false;
   byte[] actual=derive(password,Base64.getDecoder().decode(p[2]),Integer.parseInt(p[1]));
   return MessageDigest.isEqual(actual,Base64.getDecoder().decode(p[3]));
  }catch(Exception e){return false;}
 }
 private byte[] derive(String p,byte[] salt,int rounds)throws Exception{
  javax.crypto.spec.PBEKeySpec spec=new javax.crypto.spec.PBEKeySpec(p.toCharArray(),salt,rounds,256);
  try{return javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}finally{spec.clearPassword();}
 }
}
@Component
class TokenService {
 private final byte[] secret;
 TokenService(org.springframework.core.env.Environment env){
  String configured=env.getProperty("app.token.secret",env.getProperty("APP_TOKEN_SECRET","local-development-secret-change-before-deployment-2026"));
  if(configured.length()<32)throw new IllegalStateException("APP_TOKEN_SECRET must contain at least 32 characters");
  secret=configured.getBytes(StandardCharsets.UTF_8);
 }
 String issue(UserAccount u){long exp=System.currentTimeMillis()/1000+60*60*8;
  String payload=u.id+"|"+u.username+"|"+u.role+"|"+Objects.toString(u.studentId,"")+"|"+exp+"|"+u.tokenVersion;
  String body=Base64.getUrlEncoder().withoutPadding().encodeToString(payload.getBytes(StandardCharsets.UTF_8));
  return body+"."+sign(body);
 }
 Map<String,String> verify(String token){try{
  String[] parts=token.split("\\.");if(parts.length!=2||!MessageDigest.isEqual(sign(parts[0]).getBytes(StandardCharsets.UTF_8),parts[1].getBytes(StandardCharsets.UTF_8)))return null;
  String[] p=new String(Base64.getUrlDecoder().decode(parts[0]),StandardCharsets.UTF_8).split("\\|",-1);
  if(p.length!=6||Long.parseLong(p[4])<System.currentTimeMillis()/1000)return null;
  return Map.of("id",p[0],"username",p[1],"role",p[2],"studentId",p[3],"tokenVersion",p[5]);
 }catch(Exception e){return null;}}
 private String sign(String value){try{Mac mac=Mac.getInstance("HmacSHA256");mac.init(new SecretKeySpec(secret,"HmacSHA256"));return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(value.getBytes(StandardCharsets.UTF_8)));}catch(Exception e){throw new IllegalStateException(e);}}
}
@Component
class ApiAuthInterceptor implements HandlerInterceptor {
 private final TokenService tokens;
 private final UserAccountRepository accounts;
 ApiAuthInterceptor(TokenService tokens,UserAccountRepository accounts){this.tokens=tokens;this.accounts=accounts;}
 public boolean preHandle(HttpServletRequest req,HttpServletResponse res,Object handler)throws Exception{
  String path=req.getRequestURI(); if(path.equals("/api/auth/login")||path.equals("/api/health")||req.getMethod().equals("OPTIONS"))return true;
  String h=req.getHeader("Authorization");String[] a=h==null?new String[0]:h.split(" ",2);
  Map<String,String> claims=a.length==2&&a[0].equalsIgnoreCase("Bearer")?tokens.verify(a[1]):null;
  if(claims!=null){
   try { UserAccount account=accounts.findById(Long.valueOf(claims.get("id"))).orElse(null);
    if(account==null||!account.enabled||!account.username.equals(claims.get("username"))||!account.role.equals(claims.get("role"))||account.tokenVersion!=Integer.parseInt(claims.get("tokenVersion")))claims=null;
   } catch(Exception ignored){claims=null;}
  }
  if(claims==null){res.setStatus(401);res.setContentType("application/json");res.getWriter().write("{\"message\":\"Authentication required or session expired\"}");return false;}
  req.setAttribute("authClaims",claims);
  if(path.equals("/api/auth/change-password"))return true;
  String role=claims.get("role");boolean admin=role.equals("ADMIN");String method=req.getMethod();
  boolean publicRead=method.equals("GET")&&(path.equals("/api/drives")||path.equals("/api/companies")||path.equals("/api/announcements"));
  String studentId=claims.get("studentId");
  boolean ownRead=(method.equals("GET")&&(path.equals("/api/students/"+studentId)||path.equals("/api/applications/student/"+studentId)||path.equals("/api/interviews/student/"+studentId)||path.equals("/api/placements/student/"+studentId)||path.equals("/api/ai/readiness/"+studentId)));
  boolean ownUpdate=method.equals("PUT")&&path.equals("/api/students/"+studentId);
  boolean ownApply=method.equals("POST")&&path.matches("/api/applications/\\d+/"+java.util.regex.Pattern.quote(studentId));
  if(!admin&&!publicRead&&!ownRead&&!ownUpdate&&!ownApply){res.setStatus(403);res.setContentType("application/json");res.getWriter().write("{\"message\":\"Admin permission required or resource access denied\"}");return false;}
  return true;
 }
}
@Configuration
class WebConfiguration implements WebMvcConfigurer {
 private final ApiAuthInterceptor interceptor;
 WebConfiguration(ApiAuthInterceptor i){interceptor=i;}
 public void addInterceptors(InterceptorRegistry r){r.addInterceptor(interceptor).addPathPatterns("/api/**");}
}
