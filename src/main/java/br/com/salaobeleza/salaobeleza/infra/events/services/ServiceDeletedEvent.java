package br.com.salaobeleza.salaobeleza.infra.events.services;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.infra.events.DomainEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ServiceDeletedEvent extends DomainEvent {
  private final UUID id;
}
