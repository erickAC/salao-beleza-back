package br.com.salaobeleza.salaobeleza.application.service.in;

import java.util.List;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.Service;

public interface ServiceUseCase {
  Service create(UUID businessId, ServiceCreateCommand command);

  Service update(UUID serviceId, ServiceCreateCommand command);

  Service updateAvailability(UUID businessId, UUID serviceId, List<ServiceAvailabilityCommand> availability);

  Service updateActive(UUID serviceId);

  void delete(ServiceDestroyCommand command);
}
