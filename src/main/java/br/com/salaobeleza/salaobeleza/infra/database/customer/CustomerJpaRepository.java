package br.com.salaobeleza.salaobeleza.infra.database.customer;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerJpaRepository extends JpaRepository<CustomerJpaEntity, UUID>,
    JpaSpecificationExecutor<CustomerJpaEntity> {

  boolean existsByBusiness_IdAndPhoneAndActiveTrueAndIdNot(UUID businessId, String phone, UUID id);

  boolean existsByBusiness_IdAndPhoneAndActiveTrue(UUID businessId, String phone);

}
