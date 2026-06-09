package br.com.salaobeleza.salaobeleza.infra.adapters.service;

import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.domain.service.ServiceRepository;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.events.EventPublisher;
import br.com.salaobeleza.salaobeleza.infra.events.services.ServiceDeletedEvent;
import br.com.salaobeleza.salaobeleza.infra.mappers.ServiceMapper;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Transactional
@RequiredArgsConstructor
public class ServiceRepositoryAdapter implements ServiceRepository {

  private final ServiceJpaRepository serviceJpaRepository;
  private final ServiceMapper serviceMapper;
  private final EventPublisher eventPublisher;

  @Override
  public Service save(Service service) {
    ServiceJpaEntity entity = serviceJpaRepository.save(serviceMapper.toJpa(service));
    return serviceMapper.toDomain(entity);
  }

  @Override
  public Service getById(UUID id) {
    return serviceMapper.toDomain(serviceJpaRepository.getReferenceById(id));
  }

  @Override
  public Optional<Service> findById(UUID id) {
    return serviceJpaRepository.findById(id).map(serviceMapper::toDomain);
  }

  @Override
  public List<Service> findAll() {
    return serviceJpaRepository.findAll().stream().map(serviceMapper::toDomain).collect(Collectors.toList());
  }

  @Override
  public void delete(UUID id) {
    serviceJpaRepository.findById(id).ifPresent(serviceJpaRepository::delete);
    eventPublisher.publish(new ServiceDeletedEvent(id));
  }

  @Override
  public List<Service> findByBusinessId(UUID businessId) {
    return serviceJpaRepository.findByBusiness_Id(businessId).stream()
        .map(serviceMapper::toDomain)
        .collect(Collectors.toList());
  }
}
