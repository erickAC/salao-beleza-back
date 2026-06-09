package br.com.salaobeleza.salaobeleza.infra.listener.service;

import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.events.services.ServiceDeletedEvent;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class ServiceDeletedListener {

  private final SchedulingJpaRepository schedulingJpaRepository;

  @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
  public void on(ServiceDeletedEvent event) {
    boolean isExists = schedulingJpaRepository.existsByService_Id(event.getId());
    Checker.isFalse(isExists, ValidationException.messsage("Tem agendamentos vinculados a esse serviço"));
  }

}
