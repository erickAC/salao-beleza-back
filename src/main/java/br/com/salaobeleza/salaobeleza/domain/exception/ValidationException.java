package br.com.salaobeleza.salaobeleza.domain.exception;

public class ValidationException extends RuntimeException{

  public ValidationException(String message) {
    super(message);
  }

  public static ValidationException messsage(String message) {
    return new ValidationException(message);
  }

}
