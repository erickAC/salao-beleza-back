package br.com.salaobeleza.salaobeleza.infra.events;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventPublisher {

  private final ApplicationEventPublisher publisher;

  public void publish(DomainEvent event) {
    publisher.publishEvent(event);
  }

}
