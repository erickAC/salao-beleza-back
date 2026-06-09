package br.com.salaobeleza.salaobeleza.domain;

public class Business extends DomainEntity {

  private String name;
  private Address address;

  public Business() {}

  public Business(BusinessData data) {
    super();
    this.name = data.getName();
    this.address = data.getAddress();
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setAddress(Address address) {
    this.address = address;
  }

  public String getName() {
    return name;
  }

  public Address getAddress() {
    return address;
  }

}
