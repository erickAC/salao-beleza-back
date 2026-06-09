package br.com.salaobeleza.salaobeleza.infra.database.customer;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerJpaEntity extends DomainEntityJpa {

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "business_id")
  private BusinessJpaEntity business;

  @Column(name = "name")
  private String name;

  @Column(name = "phone")
  private String phone;

  @Column(name = "email")
  private String email;

  @Column(name = "notes")
  private String notes;

  @Column(name = "active")
  private boolean active;

  public CustomerJpaEntity(Customer customer) {
    setName(customer.getName());
    setPhone(customer.getPhone());
    setEmail(customer.getEmail());
    setNotes(customer.getNotes());
    setActive(customer.isActive());
  }

  public UUID getBusinessId() {
    return business.getId();
  }

}
