package br.com.salaobeleza.salaobeleza.infra.database.service;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceJpaRepository extends JpaRepository<ServiceJpaEntity, UUID> {
  List<ServiceJpaEntity> findByBusiness_Id(UUID businessId);
}
