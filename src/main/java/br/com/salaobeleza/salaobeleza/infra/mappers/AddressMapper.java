package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.domain.Address;
import br.com.salaobeleza.salaobeleza.domain.Address.AddressBuilder;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;

public class AddressMapper {

  static Address toValueObject(AddressJpa addressJpa) {
    AddressBuilder builder = new AddressBuilder()
        .name(addressJpa.getAddress())
        .number(addressJpa.getNumber())
        .city(addressJpa.getCity())
        .district(addressJpa.getDistrict())
        .postalCode(addressJpa.getPostalCode());
    return builder.build();
  }
}
