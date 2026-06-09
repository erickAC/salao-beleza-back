package br.com.salaobeleza.salaobeleza.infra.database.scheduling;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.infra.database.common.SpecUtils;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.SchedulingParams;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.data.jpa.domain.Specification;

public class SchedulingSpecification {

  public static PredicateSpecification<SchedulingJpaEntity> withService(UUID serviceId) {
    return (from, cb) -> cb.equal(from.get("service").get("id"), serviceId);
  }

  public static PredicateSpecification<SchedulingJpaEntity> withNameClient(String nameClient) {
    return (from, cb) -> cb.equal(from.get("nameClient"), nameClient);
  }

  public static Specification<SchedulingJpaEntity> build(SchedulingParams params) {
    Specification<SchedulingJpaEntity> spec = SpecUtils.empty();
    if (params.getNameClient().isPresent()) {
      spec = spec.and(withNameClient(params.getNameClient().get()));
    }
    if (params.getServiceId().isPresent()) {
      spec = spec.and(withService(params.getServiceId().get()));
    }
    return spec;
  }

}
