package br.com.salaobeleza.salaobeleza.application.customer.in;

import java.util.Optional;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;

public interface CustomerUseCase {

  Customer create(CustomerCreateCommand command);

  Customer update(UUID customerId, CustomerUpdateCommand command);

  Customer updateActive(UUID customerId, CustomerActiveCommand command);

  Optional<Customer> findById(UUID customerId);

}
