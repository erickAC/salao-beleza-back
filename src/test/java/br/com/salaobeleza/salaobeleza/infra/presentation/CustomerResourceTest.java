package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;
import br.com.salaobeleza.salaobeleza.utils.AbstractTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CustomerResourceTest extends AbstractTest {

  @Container
  private static final GenericContainer<?> postgres = new GenericContainer<>("postgres:latest");

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private BusinessJpaRepository businessJpaRepository;

  private UUID businessId;

  @BeforeEach
  void setUp() {
    AddressJpa addressJpa = new AddressJpa();
    addressJpa.setAddress("Rua Teste");
    addressJpa.setCity("Marilia");
    addressJpa.setDistrict("Centro");
    addressJpa.setPostalCode("17500070");
    addressJpa.setNumber("100");
    BusinessJpaEntity business = new BusinessJpaEntity();
    business.setName("Salão Teste");
    business.setAddress(addressJpa);
    businessJpaRepository.save(business);
    businessId = business.getId();
  }

  @Test
  void shouldCreateAndListCustomer() throws Exception {
    mockMvc.perform(post("/api/customers")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {
                  "businessId": "%s",
                  "name": "Erick",
                  "phone": "14988887777",
                  "email": "erick@test.com"
                }
                """.formatted(businessId)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.name").value("Erick"))
        .andExpect(jsonPath("$.phone").value("14988887777"));

    mockMvc.perform(get("/api/customers").param("businessId", businessId.toString()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].name").value("Erick"));
  }

  @Test
  void shouldRejectDuplicateActivePhone() throws Exception {
    String body = """
        {
          "businessId": "%s",
          "name": "Cliente A",
          "phone": "14999998888"
        }
        """.formatted(businessId);

    mockMvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(body))
        .andExpect(status().isCreated());

    mockMvc.perform(
            post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(body.replace("Cliente A", "Cliente B")))
        .andExpect(status().isBadRequest());
  }

}
