package br.com.salaobeleza.salaobeleza.infra.database.common;

import br.com.salaobeleza.salaobeleza.domain.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressJpa{

  private String address;
  private String number;
  private String city;
  private String postalCode;
  private String district;

  public AddressJpa(Address address) {
    this.address = address.getName();
    number = address.getNumber();
    city = address.getCity();
    postalCode = address.getPostalCode();
    district = address.getDistrict();
  }

}
