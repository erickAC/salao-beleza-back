package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.util.UUID;

public class SchedulingStatusCancelCommand extends SchedulingStatusUpdateCommand{

  public SchedulingStatusCancelCommand(UUID id) {
    super(id);
  }
}
