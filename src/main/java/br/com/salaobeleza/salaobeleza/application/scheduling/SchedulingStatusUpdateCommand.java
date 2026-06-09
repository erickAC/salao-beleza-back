package br.com.salaobeleza.salaobeleza.application.scheduling;

import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SchedulingStatusUpdateCommand {
  private final UUID id;
}
