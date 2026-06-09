package br.com.salaobeleza.salaobeleza.domain.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class ApiError {
  private int status;
  private String message;

  public static ApiError valueOf(HttpStatus status, String message) {
    return new ApiError(status.value(), message);
  }

}
