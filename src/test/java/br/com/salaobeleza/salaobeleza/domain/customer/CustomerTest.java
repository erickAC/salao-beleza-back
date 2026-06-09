package br.com.salaobeleza.salaobeleza.domain.customer;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer.CustomerBuilder;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CustomerTest {

  @Test
  void shouldCreateCustomer() {
    CustomerBuilder builder = Customer.builder()
        .businessId(UUID.randomUUID())
        .name("Maria")
        .phone("14999999999")
        .email("maria@email.com")
        .notes("Preferência manhã")
        .active(true);

    Customer customer = new Customer(builder);

    assertThat(customer.getName()).isEqualTo("Maria");
    assertThat(customer.getPhone()).isEqualTo("14999999999");
    assertThat(customer.isActive()).isTrue();
  }

  @Test
  void shouldToggleActive() {
    Customer customer = new Customer(Customer.builder()
        .businessId(UUID.randomUUID())
        .name("João")
        .phone("14988887777")
        .active(true));

    customer.updateActive(false);
    assertThat(customer.isActive()).isFalse();
  }

  @Test
  void shouldRejectInvalidEmail() {
    CustomerBuilder builder = Customer.builder()
        .businessId(UUID.randomUUID())
        .name("Ana")
        .phone("14988887777")
        .email("invalid");

    assertThatThrownBy(() -> new Customer(builder))
        .isInstanceOf(ValidationException.class);
  }

}
