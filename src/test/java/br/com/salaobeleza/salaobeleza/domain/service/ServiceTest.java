package br.com.salaobeleza.salaobeleza.domain.service;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.Service.ServiceBuilder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ServiceTest {

  @Test
  void testUpdate() {
    ServiceBuilder builder = Service.builder().businessId(UUID.randomUUID()).name("Corte").description("Corte")
        .durationMinutes(30).price(BigDecimal.valueOf(100D)).active(true);

    Service service = new Service(builder);

    assertThat(service.isActive()).isTrue();
    service.updateActive();
    assertThat(service.isActive()).isFalse();
  }
}