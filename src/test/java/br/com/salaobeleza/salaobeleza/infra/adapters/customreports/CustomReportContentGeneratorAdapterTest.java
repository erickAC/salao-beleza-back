package br.com.salaobeleza.salaobeleza.infra.adapters.customreports;

import java.util.List;

import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpa;
import br.com.salaobeleza.salaobeleza.infra.mappers.CustomReportMapper;
import br.com.salaobeleza.salaobeleza.utils.AbstractTest;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

class CustomReportContentGeneratorAdapterTest extends AbstractTest {

  @Autowired
  private EntityManager em;
  @Autowired
  private CustomReportMapper customReportMapper;
  private CustomReportContentGeneratorAdapter customReportContentGeneratorAdapter;
  private CustomReportJpa customReport;

  @BeforeEach
  void setUp() {
    customReportContentGeneratorAdapter = new CustomReportContentGeneratorAdapter(em);

    customReport = CustomReportJpa.builder().name("Clientes").columns(List.of("nome", "email"))
        .query("SELECT name, email FROM customer").build();

    AddressJpa addressJpa = new AddressJpa();
    addressJpa.setAddress("Avenida Santo Antonio");
    addressJpa.setCity("Marilia");
    addressJpa.setDistrict("Centro");
    addressJpa.setPostalCode("17500070");
    addressJpa.setNumber("448");
    BusinessJpaEntity business = new BusinessJpaEntity();
    business.setName("Avenida Santo Antonio");
    business.setAddress(addressJpa);
    save(business);

    CustomerJpaEntity customer = new CustomerJpaEntity();
    customer.setName("Erick");
    customer.setEmail("email@email.com");
    customer.setBusiness(business);
    customer.setPhone("(14) 99999-9999");
    save(customer);
  }

  @Test
  void testGenerateContent() {
    flush();

    String result = customReportContentGeneratorAdapter.body(customReportMapper.toDomain(customReport));

    assertThat(result).contains("Erick");
    assertThat(result).contains("email@email.com");
  }
}