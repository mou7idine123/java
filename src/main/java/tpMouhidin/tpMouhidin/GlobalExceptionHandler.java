package tpMouhidin.tpMouhidin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(RuntimeException.class)
public ResponseEntity<String> handleException(RuntimeException ex) {
return ResponseEntity.badRequest().body(ex.getMessage());
}

public GlobalExceptionHandler() {
}

@Override
public String toString() {
    return "GlobalExceptionHandler []";
}
}