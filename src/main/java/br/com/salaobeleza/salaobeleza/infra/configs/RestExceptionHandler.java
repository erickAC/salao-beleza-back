package br.com.salaobeleza.salaobeleza.infra.configs;

import br.com.salaobeleza.salaobeleza.domain.exception.ApiError;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<ApiError> handlerValidationException(ValidationException exception) {
    ApiError error = ApiError.valueOf(HttpStatus.BAD_REQUEST, exception.getMessage());
    return ResponseEntity.badRequest().body(error);
  }

}
