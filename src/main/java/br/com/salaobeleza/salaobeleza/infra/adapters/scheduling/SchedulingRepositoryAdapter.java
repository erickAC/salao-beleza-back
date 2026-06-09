package br.com.salaobeleza.salaobeleza.infra.adapters.scheduling;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingRepository;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.SchedulingMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Transactional
@RequiredArgsConstructor
public class SchedulingRepositoryAdapter implements SchedulingRepository {

  private final SchedulingJpaRepository schedulingJpaRepository;
  private final SchedulingMapper schedulingMapper;

  @Override
  public Scheduling save(Scheduling scheduling) {
    SchedulingJpaEntity entity = schedulingMapper.toJpa(scheduling);
    entity = schedulingJpaRepository.save(entity);
    return schedulingMapper.toDomain(entity);
  }

  @Override
  public Scheduling getById(UUID id) {
    SchedulingJpaEntity entity = schedulingJpaRepository.getReferenceById(id);
    return schedulingMapper.toDomain(entity);
  }

  @Override
  public Optional<Scheduling> findById(UUID id) {
    return schedulingJpaRepository.findById(id).map(schedulingMapper::toDomain);
  }

  @Override
  public List<Scheduling> findAll() {
    return schedulingJpaRepository.findAll().stream().map(schedulingMapper::toDomain).collect(Collectors.toList());
  }

  @Override
  public void delete(UUID id) {
    schedulingJpaRepository.findById(id).ifPresent(schedulingJpaRepository::delete);
  }
}
