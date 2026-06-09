package br.com.salaobeleza.salaobeleza.domain.service;

import java.util.List;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.DomainEntityRepository;

public interface ServiceRepository extends DomainEntityRepository<Service> {
  List<Service> findByBusinessId(UUID businessId);
}
