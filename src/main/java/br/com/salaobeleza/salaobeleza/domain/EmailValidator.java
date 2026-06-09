package br.com.salaobeleza.salaobeleza.domain;

import java.util.regex.Pattern;

import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import org.apache.commons.lang3.StringUtils;

public class EmailValidator implements Validator<String> {

  private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

  @Override
  public String validate(String email) {
    if (StringUtils.isBlank(email)) {
      return null;
    }
    String trimmed = email.trim();
    if (!EMAIL_PATTERN.matcher(trimmed).matches()) {
      throw ValidationException.messsage("E-mail inválido");
    }
    return trimmed;
  }
}
