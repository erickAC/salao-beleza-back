package br.com.salaobeleza.salaobeleza.application.customer.in;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerCreateCommand {

  private final UUID businessId;
  private final String name;
  private final String phone;
  private final String email;
  private final String notes;

}
