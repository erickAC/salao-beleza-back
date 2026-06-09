package br.com.salaobeleza.salaobeleza.domain.scheduling;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessData;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling.SchedulingBuilder;
import br.com.salaobeleza.salaobeleza.domain.service.Service;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SchedulingTest {

  private Scheduling scheduling;
  private Service service;
  private Business business;

  @BeforeEach
  void setUp() {
    LocalDateTime referenceDate = LocalDateTime.now();
    service = Service.builder().name("Corte").description("Corte de cabelo").durationMinutes(30)
        .price(BigDecimal.TEN).build();
    business = new Business(new BusinessData());

    SchedulingBuilder builder = Scheduling.builder().service(service).nameClient("Erick").business(business)
        .startDateTime(referenceDate.plusDays(1))
        .endDateTime(referenceDate.plusDays(2))
        .color("#0d0d0d");

    scheduling = new Scheduling(builder);
  }

  @Test
  void testValidate() {
    assertDoesNotThrow(() -> scheduling);
    assertThat(scheduling).satisfies(scheduling -> {
      assertThat(scheduling.getNameClient()).isEqualTo("Erick");
      assertThat(scheduling.getService()).isEqualTo(service);
      assertThat(scheduling.getBusiness()).isEqualTo(business);
    });
  }

  @Test
  void testValidate_ThrowsValidationException() {
    LocalDateTime referenceDate = LocalDateTime.now();
    Service service = Service.builder().name("Corte").description("Corte de cabelo").durationMinutes(30)
        .price(BigDecimal.TEN).build();
    Business business = new Business(new BusinessData());

    SchedulingBuilder builder = Scheduling.builder().service(service).nameClient("Erick").business(business)
        .startDateTime(referenceDate.minusDays(10))
        .endDateTime(referenceDate.plusDays(2))
        .color("#0d0d0d");

    assertThrows(ValidationException.class, () -> new Scheduling(builder));
  }

  @Test
  void testCancel() {
    scheduling.setStatus(SchedulingStatus.SCHEDULED);
    Assertions.assertDoesNotThrow(scheduling::cancel);
  }

  @Test
  void testCancel_WhenStatusIsDone() {
    scheduling.setStatus(SchedulingStatus.DONE);
    assertThrows(ValidationException.class, scheduling::cancel);
  }

  @Test
  void testDelete_WhenStatusIsDone() {
    scheduling.setStatus(SchedulingStatus.DONE);
    assertThrows(ValidationException.class, scheduling::checkDelete);
  }

}