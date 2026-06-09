package br.com.salaobeleza.salaobeleza.infra.database.scheduling;

import java.time.LocalDateTime;

import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingStatus;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "scheduling")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SchedulingJpaEntity extends DomainEntityJpa {

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "service_id")
  private ServiceJpaEntity service;

  @Column(name = "name_client")
  private String nameClient;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "business_id")
  private BusinessJpaEntity business;

  @Column(name = "start_date_time")
  private LocalDateTime startDateTime;

  @Column(name = "end_date_time")
  private LocalDateTime endDateTime;

  @Enumerated(EnumType.STRING)
  private SchedulingStatus status;

  private String color;

  public SchedulingJpaEntity(Scheduling scheduling) {
    setNameClient(scheduling.getNameClient());
    setStartDateTime(scheduling.getStartDateTime());
    setEndDateTime(scheduling.getEndDateTime());
    setColor(scheduling.getColor());
    setStatus(scheduling.getStatus());
  }

}
