package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingStatus;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.SchedulingParams;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.util.MultiValueMap;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SchedulingResourceTest {

  @Container
  private static final GenericContainer<?> postgres = new GenericContainer<>("postgres:latest");

  @Autowired
  private ServiceJpaRepository serviceJpaRepository;
  @Autowired
  private SchedulingJpaRepository schedulingJpaRepository;
  @Autowired
  private BusinessJpaRepository businessJpaRepository;

  @Autowired
  private MockMvc mockMvc;

  SchedulingJpaEntity schedulingJpaEntity;
  BusinessJpaEntity businessJpaEntity;

  @BeforeEach
  void setUp() {
    AddressJpa addressJpa = new AddressJpa();
    addressJpa.setAddress("Avenida Santo Antonio");
    addressJpa.setCity("Marilia");
    addressJpa.setDistrict("Centro");
    addressJpa.setPostalCode("17500070");
    addressJpa.setNumber("448");
    businessJpaEntity = new BusinessJpaEntity();
    businessJpaEntity.setName("Erick LTDA");
    businessJpaEntity.setAddress(addressJpa);
    businessJpaRepository.save(businessJpaEntity);
    ServiceJpaEntity serviceJpa = new ServiceJpaEntity();
    serviceJpa.setName("Corte");
    serviceJpa.setPrice(BigDecimal.TEN);
    serviceJpa.setDescription("Corte de cabelo");
    serviceJpa.setDurationMinutes(40);
    serviceJpa.setActive(true);
    serviceJpa.setBusiness(businessJpaEntity);
    serviceJpaRepository.save(serviceJpa);
    schedulingJpaEntity = new SchedulingJpaEntity();
    schedulingJpaEntity.setService(serviceJpa);
    schedulingJpaEntity.setNameClient("Erick");
    schedulingJpaEntity.setStartDateTime(LocalDateTime.now());
    schedulingJpaEntity.setEndDateTime(schedulingJpaEntity.getStartDateTime().plusMinutes(40));
    schedulingJpaEntity.setColor("#0d0d0d");
    schedulingJpaEntity.setBusiness(businessJpaEntity);
    schedulingJpaEntity.setStatus(SchedulingStatus.SCHEDULED);
    schedulingJpaEntity = schedulingJpaRepository.save(schedulingJpaEntity);
  }

  @Test
  void testFindAll() throws Exception {
    ResultActions actions = mockMvc.perform(get("/api/scheduling"));

    actions
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nameClient").value("Erick"));
  }

  @Test
  void testFindAll_WithParams() throws Exception {
    ServiceJpaEntity barba = new ServiceJpaEntity();
    barba.setName("Barba");
    barba.setPrice(BigDecimal.TEN);
    barba.setDescription("Barba");
    barba.setDurationMinutes(40);
    barba.setActive(true);
    barba.setBusiness(businessJpaEntity);
    serviceJpaRepository.save(barba);
    SchedulingJpaEntity schedulingJpaEntity = new SchedulingJpaEntity();
    schedulingJpaEntity.setService(barba);
    schedulingJpaEntity.setNameClient("Erick");
    schedulingJpaEntity.setStartDateTime(LocalDateTime.now());
    schedulingJpaEntity.setEndDateTime(schedulingJpaEntity.getStartDateTime().plusMinutes(40));
    schedulingJpaEntity.setColor("#0d0d0d");
    schedulingJpaEntity.setBusiness(businessJpaEntity);
    schedulingJpaEntity.setStatus(SchedulingStatus.SCHEDULED);
    schedulingJpaRepository.save(schedulingJpaEntity);

    SchedulingParams params = new SchedulingParams(barba.getId(), null);
    MultiValueMap<String, String> paramsMap = MultiValueMap.fromSingleValue(params.toMap());
    ResultActions actions = mockMvc.perform(get("/api/scheduling/query").params(paramsMap));

    actions
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[*].service.name").value("Barba"));
  }

  @Test
  void testDone() throws Exception {
    UUID schedulingId = schedulingJpaEntity.getId();
    mockMvc.perform(patch("/api/scheduling/{id}/done", schedulingId));

    SchedulingJpaEntity result = schedulingJpaRepository.getReferenceById(schedulingId);

    assertThat(result.getId()).isEqualTo(schedulingId);
    assertThat(result.getStatus()).isEqualTo(SchedulingStatus.DONE);
  }
}