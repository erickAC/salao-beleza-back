package br.com.salaobeleza.salaobeleza.infra.database.service;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.ServiceAvailability;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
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
@Table(name = "service_availability")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServiceAvailabilityJpaEntity extends DomainEntityJpa {

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "service_id")
  private ServiceJpaEntity service;

  @Enumerated(EnumType.STRING)
  @Column(name = "day_of_week")
  private DayOfWeek dayOfWeek;

  @Column(name = "start_time")
  private LocalTime startTime;

  @Column(name = "end_time")
  private LocalTime endTime;

  public ServiceAvailabilityJpaEntity(ServiceAvailability availability) {
    setId(availability.getId());
    setDayOfWeek(availability.getDayOfWeek());
    setStartTime(availability.getStartTime());
    setEndTime(availability.getEndTime());
  }

  public UUID getServiceId() {
    return service.getId();
  }
}
