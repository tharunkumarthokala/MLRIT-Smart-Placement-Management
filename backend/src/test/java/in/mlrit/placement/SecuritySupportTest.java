package in.mlrit.placement;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import static org.junit.jupiter.api.Assertions.*;

class SecuritySupportTest {
    @Test
    void passwordHashIsSaltedAndVerifiable() {
        PasswordHasher hasher = new PasswordHasher();
        String first = hasher.hash("StrongPassword#2026");
        String second = hasher.hash("StrongPassword#2026");
        assertNotEquals(first, second, "Each password hash should use a fresh salt");
        assertTrue(hasher.matches("StrongPassword#2026", first));
        assertFalse(hasher.matches("wrong-password", first));
    }

    @Test
    void signedTokenCarriesRoleAndVersionClaims() {
        MockEnvironment environment = new MockEnvironment()
                .withProperty("app.token.secret", "test-only-secret-with-more-than-32-characters");
        TokenService tokens = new TokenService(environment);
        UserAccount account = new UserAccount();
        account.id = 42L;
        account.username = "student-test";
        account.role = "STUDENT";
        account.studentId = 7L;
        account.tokenVersion = 3;

        String token = tokens.issue(account);
        var claims = tokens.verify(token);
        assertNotNull(claims);
        assertEquals("42", claims.get("id"));
        assertEquals("STUDENT", claims.get("role"));
        assertEquals("7", claims.get("studentId"));
        assertEquals("3", claims.get("tokenVersion"));
        assertNull(tokens.verify(token + "tampered"));
    }
}
