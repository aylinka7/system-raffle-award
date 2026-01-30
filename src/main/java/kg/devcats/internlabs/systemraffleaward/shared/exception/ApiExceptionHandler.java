package kg.devcats.internlabs.systemraffleaward.shared.exception;

import jakarta.servlet.http.HttpServletRequest;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.exception.UserAlreadyExistsException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class ApiExceptionHandler {

  @ExceptionHandler(UnauthorizedException.class)
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public Map<String, Object> unauthorized(UnauthorizedException ex, HttpServletRequest req) {
    return base("unauthorized", ex.getMessage());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String, Object> validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    Map<String, String> errors = new HashMap<>();
    for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
      errors.put(fe.getField(), fe.getDefaultMessage());
    }
    Map<String, Object> body = base("validation_error", "Invalid request");
    body.put("fields", errors);
    return body;
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public Map<String, Object> unknown(Exception ex, HttpServletRequest req) {
    log.error(ex.getMessage(), ex);
    return base("internal_error", "Something went wrong");
  }

  @ExceptionHandler(UserAlreadyExistsException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public Map<String, Object> userAlreadyExists(UserAlreadyExistsException ex, HttpServletRequest req) {
    return base("user_already_exists", ex.getMessage());
  }

  private Map<String, Object> base(String code, String message) {
    Map<String, Object> map = new HashMap<>();
    map.put("timestamp", Instant.now().toString());
    map.put("code", code);
    map.put("message", message);
    return map;
  }
}
