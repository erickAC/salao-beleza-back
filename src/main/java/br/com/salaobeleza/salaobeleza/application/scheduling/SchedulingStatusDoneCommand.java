package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.util.UUID;

public class SchedulingStatusDoneCommand extends SchedulingStatusUpdateCommand{

  public SchedulingStatusDoneCommand(UUID id) {
    super(id);
  }
}
