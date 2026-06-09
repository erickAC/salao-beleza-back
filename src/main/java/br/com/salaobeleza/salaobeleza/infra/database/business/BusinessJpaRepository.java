package br.com.salaobeleza.salaobeleza.infra.database.business;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessJpaRepository extends JpaRepository<BusinessJpaEntity, UUID> {
}
