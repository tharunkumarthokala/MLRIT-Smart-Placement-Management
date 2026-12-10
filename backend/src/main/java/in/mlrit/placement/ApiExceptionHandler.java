package in.mlrit.placement;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
class ApiExceptionHandler {
 @ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> notFound(NoSuchElementException e){return ResponseEntity.status(404).body(Map.of("message",Objects.toString(e.getMessage(),"Record not found")));}
 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",Objects.toString(e.getMessage(),"Invalid request")));}
 @ExceptionHandler(Exception.class) ResponseEntity<?> serverError(Exception e){return ResponseEntity.status(500).body(Map.of("message","Unexpected server error. Check the backend console for details."));}
}
