package br.com.salaobeleza.salaobeleza.infra.database.customer;

import br.com.salaobeleza.salaobeleza.infra.database.common.SpecUtils;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.CustomerParams;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.data.jpa.domain.Specification;

public class CustomerSpecification {

  public static PredicateSpecification<CustomerJpaEntity> withBusinessId(java.util.UUID businessId) {
    return (from, cb) -> cb.equal(from.get("business").get("id"), businessId);
  }

  public static PredicateSpecification<CustomerJpaEntity> withNameContaining(String name) {
    return (from, cb) -> cb.like(cb.lower(from.get("name")), "%" + name.toLowerCase() + "%");
  }

  public static PredicateSpecification<CustomerJpaEntity> withPhoneContaining(String phone) {
    String normalized = phone.replaceAll("\\D", "");
    return (from, cb) -> cb.like(from.get("phone"), "%" + normalized + "%");
  }

  public static PredicateSpecification<CustomerJpaEntity> withActive(boolean active) {
    return (from, cb) -> cb.equal(from.get("active"), active);
  }

  public static Specification<CustomerJpaEntity> build(CustomerParams params) {
    Specification<CustomerJpaEntity> spec = SpecUtils.empty();
    spec = spec.and(withBusinessId(params.getBusinessId()));
    if (params.getName().isPresent()) {
      spec = spec.and(withNameContaining(params.getName().get()));
    }
    if (params.getPhone().isPresent()) {
      spec = spec.and(withPhoneContaining(params.getPhone().get()));
    }
    if (params.getActive().isPresent()) {
      spec = spec.and(withActive(params.getActive().get()));
    }
    return spec;
  }

}
