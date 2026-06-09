package br.com.salaobeleza.salaobeleza.infra.database.scheduling;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SchedulingJpaRepository extends JpaRepository<SchedulingJpaEntity, UUID>,
    JpaSpecificationExecutor<SchedulingJpaEntity> {

  boolean existsByService_Id(UUID id);

}
