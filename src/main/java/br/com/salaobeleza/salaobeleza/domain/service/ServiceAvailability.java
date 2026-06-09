package br.com.salaobeleza.salaobeleza.domain.service;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.DomainEntity;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.Builder;

@Builder
public class ServiceAvailability extends DomainEntity {

  private UUID serviceId;
  private DayOfWeek dayOfWeek;
  private LocalTime startTime;
  private LocalTime endTime;

  public ServiceAvailability(ServiceAvailabilityBuilder builder) {
    ServiceAvailability build = builder.build();
    new ServiceAvailability(build.serviceId, build.dayOfWeek, build.startTime, build.endTime);
  }

  public ServiceAvailability(UUID serviceId, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime) {
    this.serviceId = Checker.notNull(serviceId, ValidationException.messsage("Serviço é obrigatório"));
    this.dayOfWeek = Checker.notNull(dayOfWeek, ValidationException.messsage("Dia da semana é obrigatório"));
    this.startTime = Checker.notNull(startTime, ValidationException.messsage("Tempo inicial é obrigatório"));
    this.endTime = Checker.notNull(endTime, ValidationException.messsage("Tempo final é obrigatório"));
    validateTimeRange();
  }

  public void validateTimeRange() {
    if (!startTime.isBefore(endTime)) {
      throw new ValidationException("Intervalo de horario invalido para disponibilidade");
    }
  }

  public UUID getServiceId() {
    return serviceId;
  }

  public DayOfWeek getDayOfWeek() {
    return dayOfWeek;
  }

  public LocalTime getStartTime() {
    return startTime;
  }

  public LocalTime getEndTime() {
    return endTime;
  }
}
