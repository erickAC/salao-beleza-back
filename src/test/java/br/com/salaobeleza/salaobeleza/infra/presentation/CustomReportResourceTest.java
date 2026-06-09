package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.List;

import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpa;
import br.com.salaobeleza.salaobeleza.utils.AbstractTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CustomReportResourceTest extends AbstractTest {

  @Autowired
  private MockMvc mockMvc;

  private CustomReportJpa customReport;

  @BeforeEach
  void setUp() {
    customReport = CustomReportJpa.builder().name("Clientes").columns(List.of("nome", "email"))
        .query("SELECT name, email FROM customer").build();
    save(customReport);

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
  void download() throws Exception {
    ResultActions actions = mockMvc.perform(get("/api/report/{id}/file", customReport.getId()));

    actions.andExpect(status().isOk());
    actions.andExpect(content().contentType(MediaType.APPLICATION_OCTET_STREAM));
  }
}