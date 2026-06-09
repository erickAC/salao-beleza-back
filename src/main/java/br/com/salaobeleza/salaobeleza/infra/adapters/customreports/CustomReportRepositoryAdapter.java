package br.com.salaobeleza.salaobeleza.infra.adapters.customreports;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportRepository;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.CustomReportMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class CustomReportRepositoryAdapter implements CustomReportRepository {

  private final CustomReportJpaRepository customReportJpaRepository;
  private final CustomReportMapper customReportMapper;

  @Override
  public CustomReport save(CustomReport customReport) {
    CustomReportJpa jpa = customReportMapper.toJpa(customReport);
    jpa = customReportJpaRepository.save(jpa);
    return customReportMapper.toDomain(jpa);
  }

  @Override
  public CustomReport getById(UUID id) {
    CustomReportJpa jpa = customReportJpaRepository.getReferenceById(id);
    return customReportMapper.toDomain(jpa);
  }

  @Override
  public Optional<CustomReport> findById(UUID id) {
    return customReportJpaRepository.findById(id).map(customReportMapper::toDomain);
  }

  @Override
  public List<CustomReport> findAll() {
    return customReportJpaRepository.findAll().stream().map(customReportMapper::toDomain).toList();
  }

  @Override
  public void delete(UUID id) {
    customReportJpaRepository.findById(id).ifPresent(customReportJpaRepository::delete);
  }
}
