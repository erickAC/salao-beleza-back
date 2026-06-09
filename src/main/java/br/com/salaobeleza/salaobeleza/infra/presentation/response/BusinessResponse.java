package br.com.salaobeleza.salaobeleza.infra.presentation.response;

import br.com.salaobeleza.salaobeleza.domain.Address;
import br.com.salaobeleza.salaobeleza.domain.Business;
import lombok.Getter;

@Getter
public class BusinessResponse {

  private final String name;
  private final Address address;

  public BusinessResponse(Business business) {
    name = business.getName();
    address = business.getAddress();
  }
}
