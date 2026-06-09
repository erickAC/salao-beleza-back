package br.com.salaobeleza.salaobeleza.shared;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Objects;

import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import lombok.experimental.UtilityClass;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

@UtilityClass
public class Checker {

  public static String sanitizeString(String value, ValidationException exception) {
    if (StringUtils.isEmpty(value)) {
      throw exception;
    }
    return value;
  }

  public static <T> T notNull(T value, ValidationException exception) {
    if (Objects.isNull(value)) {
      throw exception;
    }
    return value;
  }

  public static BigDecimal positive(BigDecimal value, ValidationException exception) {
    notNull(value, ValidationException.messsage("Valor não deve ser nulo"));
    if (value.compareTo(BigDecimal.ZERO) <= 0) {
      throw exception;
    }
    return value;
  }

  public static Integer positive(Integer value, ValidationException exception) {
    notNull(value, ValidationException.messsage("Valor não deve ser nulo"));
    if (value.compareTo(0) <= 0) {
      throw exception;
    }
    return value;
  }

  public static void isEmpty(Collection<?> collection, ValidationException exception) {
    if (CollectionUtils.isNotEmpty(collection)) {
      throw exception;
    }
  }

  public static void isFalse(boolean value, ValidationException exception) {
    if (value) {
      throw exception;
    }
  }

}
