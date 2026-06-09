package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.domain.service.Service.ServiceBuilder;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.ServiceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@NoRepositoryBean
public class ServiceMapper {

  private final BusinessJpaRepository businessJpaRepository;

  public Service toDomain(ServiceJpaEntity entity) {
    ServiceBuilder serviceBuilder = serviceBuilder(entity);
    Service service = new Service(serviceBuilder);
    service.setId(entity.getId());
    return service;
  }

  private static ServiceBuilder serviceBuilder(ServiceJpaEntity entity) {
    return Service.builder()
        .name(entity.getName())
        .price(entity.getPrice())
        .active(entity.isActive())
        .businessId(entity.getBusinessId())
        .description(entity.getDescription())
        .durationMinutes(entity.getDurationMinutes());
  }

  public ServiceJpaEntity toJpa(Service service) {
    ServiceJpaEntity entity = new ServiceJpaEntity(service);
    businessJpaRepository.findById(service.getBusinessId()).ifPresent(entity::setBusiness);
    return entity;
  }

  public ServiceResponse toResponse(ServiceJpaEntity service) {
    return new ServiceResponse(service);
  }

  public ServiceResponse toResponse(Service service) {
    return new ServiceResponse(service);
  }

}
