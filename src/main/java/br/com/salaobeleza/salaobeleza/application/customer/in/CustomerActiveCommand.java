package br.com.salaobeleza.salaobeleza.application.customer.in;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerActiveCommand {

  private final boolean active;

}
