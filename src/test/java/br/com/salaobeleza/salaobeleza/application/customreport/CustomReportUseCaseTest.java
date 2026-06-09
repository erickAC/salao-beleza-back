package br.com.salaobeleza.salaobeleza.application.customreport;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportRepository;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.utils.AbstractTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

class CustomReportUseCaseTest extends AbstractTest {

  @Autowired
  private CustomReportRepository customReportRepository;

  private CustomReportUseCase customReportUseCase;

  @BeforeEach
  void setUp() {
    customReportUseCase = new CustomReportUseCaseImpl(customReportRepository);
  }

  @Test
  void testCreate() {
    var command = new CustomReportCreateCommand();
    command.setName("Relatório de clientes");
    command.setQuery("SELECT name, email FROM customer");
    command.setColumns("name;email");

    CustomReport result = customReportUseCase.create(command);
    assertThat(result).satisfies(report -> {
      assertThat(report.getName()).isEqualTo("Relatório de clientes");
      assertThat(report.getQuery()).isEqualTo("SELECT name, email FROM customer");
      assertThat(report.getColumns()).containsExactly("name", "email");
    });
  }

  @Test
  void testCreate_WhenQuery_IsNotPermitted() {
    var command = new CustomReportCreateCommand();
    command.setName("Relatório de clientes");
    command.setQuery("INSERT INTO customer(name, email) VALUES ('aaaa', 'aaaa')");
    command.setColumns("name;email");

    Throwable throwable = catchThrowable(() -> customReportUseCase.create(command));

    assertThat(throwable).isInstanceOf(ValidationException.class);
  }

  @Test
  void testCreate_WhenColumns_IsZero() {
    var command = new CustomReportCreateCommand();
    command.setName("Relatório de clientes");
    command.setQuery("SELECT name, email FROM customer");
    command.setColumns("");

    Throwable throwable = catchThrowable(() -> customReportUseCase.create(command));

    assertThat(throwable).isInstanceOf(ValidationException.class);
  }

  @Test
  void testDelete() {
    var command = new CustomReportCreateCommand();
    command.setName("Relatório de clientes");
    command.setQuery("SELECT name, email FROM customer");
    command.setColumns("name;email");

    CustomReport customReport = customReportUseCase.create(command);

    customReportUseCase.delete(customReport.getId());

    assertThat(customReportRepository.findById(customReport.getId())).isEmpty();
  }

  @Test
  void testUpdate() {
    var command = new CustomReportCreateCommand();
    command.setName("Relatório de clientes");
    command.setQuery("SELECT name, email FROM customer");
    command.setColumns("name;email");

    CustomReport customCreated = customReportUseCase.create(command);

    command.setName("Relatório de clientes com celular");
    command.setQuery("SELECT name, email, phone FROM customer");
    command.setColumns("name;email;celular");

    CustomReport result = customReportUseCase.update(customCreated.getId(), command);

    assertThat(result).satisfies(report -> {
      assertThat(report.getName()).isEqualTo("Relatório de clientes com celular");
      assertThat(report.getColumns()).contains("name", "email", "celular");
    });
  }
}