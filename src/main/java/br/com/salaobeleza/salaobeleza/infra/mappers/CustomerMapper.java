package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.domain.customer.Customer.CustomerBuilder;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerMapper {

  private final BusinessJpaRepository businessJpaRepository;
  private final CustomerJpaRepository customerJpaRepository;

  public Customer toDomain(CustomerJpaEntity entity) {
    CustomerBuilder builder = customerBuilder(entity);
    Customer customer = new Customer(builder);
    customer.setId(entity.getId());
    return customer;
  }

  private static CustomerBuilder customerBuilder(CustomerJpaEntity entity) {
    return Customer.builder()
        .businessId(entity.getBusinessId())
        .name(entity.getName())
        .phone(entity.getPhone())
        .email(entity.getEmail())
        .notes(entity.getNotes())
        .active(entity.isActive());
  }

  public CustomerJpaEntity toJpa(Customer customer) {
    CustomerJpaEntity entity = new CustomerJpaEntity();
    entity.setName(customer.getName());
    entity.setPhone(customer.getPhone());
    entity.setEmail(customer.getEmail());
    entity.setNotes(customer.getNotes());
    entity.setActive(customer.isActive());
    customerJpaRepository.findById(customer.getId()).map(CustomerJpaEntity::getId).ifPresent(entity::setId);
    businessJpaRepository.findById(customer.getBusinessId()).ifPresent(entity::setBusiness);
    return entity;
  }

  public CustomerResponse toResponse(CustomerJpaEntity entity) {
    return new CustomerResponse(entity);
  }

  public CustomerResponse toResponse(Customer customer) {
    return new CustomerResponse(customer);
  }

}
