package br.com.salaobeleza.salaobeleza.domain.customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.DomainEntityRepository;

public interface CustomerRepository extends DomainEntityRepository<Customer> {

  boolean existsActiveByBusinessIdAndPhone(UUID businessId, String phone, UUID excludeCustomerId);

}
