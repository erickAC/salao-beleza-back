package br.com.salaobeleza.salaobeleza.infra.database.customreports;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomReportJpaRepository extends JpaRepository<CustomReportJpa, UUID>, JpaSpecificationExecutor<CustomReportJpa> {
}
