package br.com.salaobeleza.salaobeleza.application.business.in;

import br.com.salaobeleza.salaobeleza.domain.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BusinessCreateCommand {

  public final String name;
  private final Address address;

}
