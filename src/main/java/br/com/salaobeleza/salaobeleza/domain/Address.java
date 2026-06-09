package br.com.salaobeleza.salaobeleza.domain;

public class Address {

  private String name;
  private String number;
  private String city;
  private String postalCode;
  private String district;

  public Address(String name, String number, String city, String postalCode, String district) {
    this.name = name;
    this.number = number;
    this.city = city;
    this.postalCode = postalCode;
    this.district = district;
  }

  public String getName() {
    return name;
  }

  public String getNumber() {
    return number;
  }

  public String getCity() {
    return city;
  }

  public String getPostalCode() {
    return postalCode;
  }

  public String getDistrict() {
    return district;
  }

  public static AddressBuilder builder() {
    return new AddressBuilder();
  }

  public static class AddressBuilder {
    private String name;
    private String number;
    private String city;
    private String postalCode;
    private String district;

    public AddressBuilder name(String name) {
      this.name = name;
      return this;
    }

    public AddressBuilder number(String number) {
      this.number = number;
      return this;
    }

    public AddressBuilder city(String city) {
      this.city = city;
      return this;
    }

    public AddressBuilder postalCode(String postalCode) {
      this.postalCode = postalCode;
      return this;
    }

    public AddressBuilder district(String district) {
      this.district = district;
      return this;
    }

    public Address build() {
      return new Address(name, number, city, postalCode, district);
    }
  }
}
