package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling.SchedulingBuilder;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SchedulingMapper {

  private final SchedulingJpaRepository schedulingJpaRepository;
  private final ServiceJpaRepository serviceJpaRepository;
  private final BusinessJpaRepository businessJpaRepository;
  private final ServiceMapper serviceMapper;
  private final BusinessMapper businessMapper;

  public SchedulingJpaEntity toJpa(Scheduling scheduling) {
    SchedulingJpaEntity entity = new SchedulingJpaEntity(scheduling);
    schedulingJpaRepository.findById(scheduling.getId()).map(SchedulingJpaEntity::getId).ifPresent(entity::setId);
    serviceJpaRepository.findById(scheduling.getService().getId()).ifPresent(entity::setService);
    businessJpaRepository.findById(scheduling.getBusiness().getId()).ifPresent(entity::setBusiness);
    return entity;
  }

  public Scheduling toDomain(SchedulingJpaEntity entity) {
    Scheduling scheduling = Scheduling.builder()
        .service(serviceMapper.toDomain(entity.getService()))
        .nameClient(entity.getNameClient())
        .business(businessMapper.toDomain(entity.getBusiness()))
        .startDateTime(entity.getStartDateTime())
        .endDateTime(entity.getEndDateTime())
        .color(entity.getColor()).status(entity.getStatus()).build();
    scheduling.setId(entity.getId());
    return scheduling;
  }

}
