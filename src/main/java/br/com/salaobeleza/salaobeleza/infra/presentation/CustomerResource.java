package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerActiveCommand;
import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerCreateCommand;
import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerUpdateCommand;
import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerUseCase;
import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerSpecification;
import br.com.salaobeleza.salaobeleza.infra.mappers.CustomerMapper;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.CustomerParams;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerResource extends AbstractQueryResource<CustomerJpaEntity, CustomerJpaRepository, CustomerParams> {

  private final CustomerUseCase customerUseCase;
  private final CustomerMapper customerMapper;
  private final CustomerJpaRepository customerJpaRepository;

  @Override
  public CustomerJpaRepository repository() {
    return customerJpaRepository;
  }

  @Override
  public Specification<CustomerJpaEntity> specification(CustomerParams params) {
    return CustomerSpecification.build(params);
  }

  @PostMapping
  public ResponseEntity<CustomerResponse> create(@RequestBody CustomerCreateCommand command) {
    Customer customer = customerUseCase.create(command);
    return ResponseEntity.status(HttpStatus.CREATED).body(customerMapper.toResponse(customer));
  }

  @PutMapping("/{customerId}")
  public ResponseEntity<CustomerResponse> update(@PathVariable UUID customerId,
      @RequestBody CustomerUpdateCommand command) {
    return ResponseEntity.ok(customerMapper.toResponse(customerUseCase.update(customerId, command)));
  }

  @PatchMapping("/{customerId}/active")
  public ResponseEntity<CustomerResponse> updateActive(@PathVariable UUID customerId,
      @RequestBody CustomerActiveCommand command) {
    return ResponseEntity.ok(customerMapper.toResponse(customerUseCase.updateActive(customerId, command)));
  }

}
