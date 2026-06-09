package br.com.salaobeleza.salaobeleza.infra.presentation.response;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ServiceResponse {
  private final UUID id;
  private final UUID businessId;
  private final String name;
  private final String description;
  private final Integer durationMinutes;
  private final BigDecimal price;
  private final boolean active;

  public ServiceResponse(ServiceJpaEntity entity) {
    id = entity.getId();
    businessId = entity.getBusiness().getId();
    name = entity.getName();
    description = entity.getDescription();
    durationMinutes = entity.getDurationMinutes();
    price = entity.getPrice();
    active = entity.isActive();
  }

  public ServiceResponse(Service service) {
    id = service.getId();
    businessId = service.getBusinessId();
    name = service.getName();
    description = service.getDescription();
    durationMinutes = service.getDurationMinutes();
    price = service.getPrice();
    active = service.isActive();
  }
}
