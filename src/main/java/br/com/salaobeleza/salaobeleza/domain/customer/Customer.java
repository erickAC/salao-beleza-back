package br.com.salaobeleza.salaobeleza.domain.customer;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.DomainEntity;
import br.com.salaobeleza.salaobeleza.domain.EmailValidator;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(access = AccessLevel.PUBLIC)
public class Customer extends DomainEntity {

  private UUID businessId;
  private String name;
  private String phone;
  private String email;
  private String notes;
  private boolean active;

  public Customer(CustomerBuilder builder) {
    super();
    businessId = Checker.notNull(builder.businessId, ValidationException.messsage("Empresa deve estar vinculada ao cliente"));
    update(builder);
    active = true;
  }

  public void update(CustomerBuilder builder) {
    Customer build = builder.build();
    update(build.name, build.phone, build.email, build.notes, build.active);
  }

  public void update(String name, String phone, String email, String notes, boolean active) {
    this.name = Checker.sanitizeString(name, ValidationException.messsage("Nome do cliente é obrigatório"));
    this.phone = Checker.sanitizeString(phone, ValidationException.messsage("Telefone do cliente é obrigatório"));
    this.email = new EmailValidator().validate(email);
    this.notes = notes;
    this.active = active;
  }

  public void updateActive(boolean active) {
    this.active = active;
  }

}
