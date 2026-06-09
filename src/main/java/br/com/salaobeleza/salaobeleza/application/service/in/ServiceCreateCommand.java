package br.com.salaobeleza.salaobeleza.application.service.in;

import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ServiceCreateCommand {
  private final String name;
  private final String description;
  private final Integer durationMinutes;
  private final BigDecimal price;
  private final List<ServiceAvailabilityCommand> availabilities;
}
