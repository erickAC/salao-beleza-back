package br.com.salaobeleza.salaobeleza.application.service.in;

import java.util.List;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.domain.service.Service.ServiceBuilder;
import br.com.salaobeleza.salaobeleza.domain.service.ServiceRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ServiceUseCaseImpl implements ServiceUseCase {

  private final ServiceRepository serviceRepository;

  @Override
  public Service create(UUID businessId, ServiceCreateCommand command) {
    ServiceBuilder serviceBuilder = serviceBuilder(businessId, command);
    Service service = new Service(serviceBuilder);
    return serviceRepository.save(service);
  }

  @Override
  public Service update(UUID serviceId, ServiceCreateCommand command) {
    Service service = serviceRepository.getById(serviceId);
    ServiceBuilder serviceBuilder = serviceBuilder(service.getId(), command);
    service.update(serviceBuilder);
    return serviceRepository.save(service);
  }

  @Override
  public Service updateAvailability(UUID businessId, UUID serviceId, List<ServiceAvailabilityCommand> commands) {
    Service service = serviceRepository.getById(serviceId);
    return serviceRepository.save(service);
  }

  @Override
  public Service updateActive(UUID serviceId) {
    Service service = serviceRepository.getById(serviceId);
    service.updateActive();
    return serviceRepository.save(service);
  }

  @Override
  public void delete(ServiceDestroyCommand command) {
    serviceRepository.delete(command.getId());
  }

  private static ServiceBuilder serviceBuilder(UUID businessId, ServiceCreateCommand command) {
    return Service.builder().businessId(businessId).name(command.getName())
        .description(command.getDescription())
        .durationMinutes(command.getDurationMinutes())
        .price(command.getPrice());
  }

}
