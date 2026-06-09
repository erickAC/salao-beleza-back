package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SchedulingCreateCommand {

  private final UUID serviceId;
  private final UUID businessId;
  private final String nameClient;
  private final LocalDateTime startDateTime;
  private final LocalDateTime endDateTime;
  private final String color;

}
