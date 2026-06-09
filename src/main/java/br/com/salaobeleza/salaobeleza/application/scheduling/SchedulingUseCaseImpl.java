package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling.SchedulingBuilder;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingRepository;
import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.domain.service.ServiceRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SchedulingUseCaseImpl implements SchedulingUseCase {

  private final SchedulingRepository schedulingRepository;
  private final ServiceRepository serviceRepository;
  private final BusinessRepository businessRepository;

  @Override
  public Scheduling save(SchedulingCreateCommand command) {
    Service service = serviceRepository.getById(command.getServiceId());
    Business business = businessRepository.getById(command.getBusinessId());
    Scheduling scheduling = new Scheduling(schedulingBuilder(command, business, service));
    return schedulingRepository.save(scheduling);
  }

  @Override
  public void done(SchedulingStatusDoneCommand command) {
    schedulingRepository.findById(command.getId()).ifPresent(scheduling -> {
      scheduling.done();
      schedulingRepository.save(scheduling);
    });
  }

  @Override
  public void cancel(SchedulingStatusCancelCommand command) {
    schedulingRepository.findById(command.getId()).ifPresent(scheduling -> {
      scheduling.cancel();
      schedulingRepository.save(scheduling);
    });
  }

  @Override
  public void delete(UUID id) {
    schedulingRepository.findById(id).ifPresent(scheduling -> {
      scheduling.checkDelete();
      schedulingRepository.delete(id);
    });
  }

  private static SchedulingBuilder schedulingBuilder(SchedulingCreateCommand command, Business business,
      Service service) {
    return Scheduling.builder().business(business).service(service).nameClient(command.getNameClient())
        .startDateTime(command.getStartDateTime()).endDateTime(command.getEndDateTime()).color(command.getColor());
  }
}
