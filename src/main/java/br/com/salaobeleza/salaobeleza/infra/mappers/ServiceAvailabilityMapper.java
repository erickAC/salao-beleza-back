package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.service.ServiceAvailability;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceAvailabilityJpaEntity;

public class ServiceAvailabilityMapper {

  public static ServiceAvailabilityJpaEntity toJpa(ServiceAvailability availability) {
    return new ServiceAvailabilityJpaEntity(availability);
  }

  public static ServiceAvailability toDomain(ServiceAvailabilityJpaEntity entity) {
    return ServiceAvailability.builder()
        .serviceId(entity.getServiceId())
        .startTime(entity.getStartTime())
        .endTime(entity.getEndTime())
        .dayOfWeek(entity.getDayOfWeek())
        .build();
  }

}
