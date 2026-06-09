package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomReportMapper {

  private final CustomReportJpaRepository customReportJpaRepository;

  public CustomReport toDomain(CustomReportJpa jpa) {
    return CustomReport.builder()
        .name(jpa.getName())
        .query(jpa.getQuery())
        .columns(jpa.getColumns()).build();
  }

  public CustomReportJpa toJpa(CustomReport domain) {
    CustomReportJpa jpa = CustomReportJpa.builder().name(domain.getName()).columns(domain.getColumns())
        .query(domain.getQuery()).build();
    customReportJpaRepository.findById(domain.getId()).map(DomainEntityJpa::getId).ifPresent(jpa::setId);
    return jpa;
  }

}
