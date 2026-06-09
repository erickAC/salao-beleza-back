package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;

public interface SchedulingUseCase {

  Scheduling save(SchedulingCreateCommand command);

  void done(SchedulingStatusDoneCommand command);

  void cancel(SchedulingStatusCancelCommand command);

  void delete(UUID id);

}
