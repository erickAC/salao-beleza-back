package br.com.salaobeleza.salaobeleza.infra.database.common;

import org.springframework.data.jpa.domain.Specification;

public class SpecUtils {

  public static <T extends DomainEntityJpa> Specification<T> empty() {
    return (root, query, cb) -> cb.conjunction();
  }

}
