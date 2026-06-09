package br.com.salaobeleza.salaobeleza.domain.scheduling;

import java.time.LocalDateTime;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.DomainEntity;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Scheduling extends DomainEntity implements Comparable<LocalDateTime> {

  private Service service;
  private String nameClient;
  private Business business;
  private LocalDateTime startDateTime;
  private LocalDateTime endDateTime;
  private SchedulingStatus status = SchedulingStatus.SCHEDULED;
  private String color;

  public Scheduling(SchedulingBuilder builder) {
    service = Checker.notNull(builder.service, ValidationException.messsage("Serviço é obrigatório"));
    nameClient = Checker.sanitizeString(builder.nameClient, ValidationException.messsage("Nome do cliente é obrigatório"));
    business = Checker.notNull(builder.business, ValidationException.messsage("Empresa é obrigatório"));
    startDateTime = Checker.notNull(builder.startDateTime, ValidationException.messsage("Data de inicio é obrigatório"));
    endDateTime = Checker.notNull(builder.endDateTime, ValidationException.messsage("Data de inicio é obrigatório"));
    color = builder.color;
    validate();
  }

  public void cancel() {
    if (status.isCancellable()) {
      this.status = SchedulingStatus.CANCELLED;
      return;
    }
    throw ValidationException.messsage("Agendamento não pode ser cancelado");
  }

  public void done() {
    if (this.status.equals(SchedulingStatus.CANCELLED)) {
      throw ValidationException.messsage("Agendamento já foi cancelado");
    }
    if (this.status.equals(SchedulingStatus.DONE)) {
      throw ValidationException.messsage("Agendamento já foi concluido");
    }
    this.status = SchedulingStatus.DONE;
  }

  public void checkDelete() {
    if (!status.isDelete()) {
      throw ValidationException.messsage("Agendamento não pode ser excluido");
    }
  }

  private void validate() {
    if (LocalDateTime.now().toLocalDate().isAfter(startDateTime.toLocalDate())) {
      throw new ValidationException("Data de inicio deve ser menor que a data atual");
    }
    if (endDateTime.toLocalDate().isBefore(startDateTime.toLocalDate())) {
      throw new ValidationException("Data de fim deve ser maior que a data de inicio");
    }
  }

  @Override
  public int compareTo(LocalDateTime o) {
    return o.compareTo(startDateTime);
  }
}
