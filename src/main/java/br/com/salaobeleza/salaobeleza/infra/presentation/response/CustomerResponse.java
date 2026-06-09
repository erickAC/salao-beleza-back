package br.com.salaobeleza.salaobeleza.infra.presentation.response;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerResponse {

  private final UUID id;
  private final UUID businessId;
  private final String name;
  private final String phone;
  private final String email;
  private final String notes;
  private final boolean active;

  public CustomerResponse(CustomerJpaEntity entity) {
    id = entity.getId();
    businessId = entity.getBusiness().getId();
    name = entity.getName();
    phone = entity.getPhone();
    email = entity.getEmail();
    notes = entity.getNotes();
    active = entity.isActive();
  }

  public CustomerResponse(Customer customer) {
    id = customer.getId();
    businessId = customer.getBusinessId();
    name = customer.getName();
    phone = customer.getPhone();
    email = customer.getEmail();
    notes = customer.getNotes();
    active = customer.isActive();
  }

}
