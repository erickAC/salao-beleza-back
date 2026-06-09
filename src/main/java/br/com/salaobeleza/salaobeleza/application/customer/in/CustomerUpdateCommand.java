package br.com.salaobeleza.salaobeleza.application.customer.in;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerUpdateCommand {

  private final String name;
  private final String phone;
  private final String email;
  private final String notes;

}
