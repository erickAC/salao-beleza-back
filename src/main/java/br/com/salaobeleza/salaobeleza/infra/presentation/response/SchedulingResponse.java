package br.com.salaobeleza.salaobeleza.infra.presentation.response;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SchedulingResponse {

  private final UUID id;
  private final BusinessResponse business;
  private final ServiceResponse service;
  private final String nameClient;
  private final LocalDateTime startDateTime;
  private final LocalDateTime endDateTime;
  private final String color;
  private final SchedulingStatus status;

  public SchedulingResponse(Scheduling scheduling) {
    id = scheduling.getId();
    business = new BusinessResponse(scheduling.getBusiness());
    service = new ServiceResponse(scheduling.getService());
    nameClient = scheduling.getNameClient();
    startDateTime = scheduling.getStartDateTime();
    endDateTime = scheduling.getEndDateTime();
    color = scheduling.getColor();
    status = scheduling.getStatus();
  }

}
