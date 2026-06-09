package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingCreateCommand;
import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingStatusCancelCommand;
import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingStatusDoneCommand;
import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingUseCase;
import br.com.salaobeleza.salaobeleza.domain.scheduling.Scheduling;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingRepository;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.database.scheduling.SchedulingSpecification;
import br.com.salaobeleza.salaobeleza.infra.mappers.SchedulingMapper;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.SchedulingParams;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.SchedulingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scheduling")
@RequiredArgsConstructor
public class SchedulingResource {

  private final SchedulingUseCase schedulingUseCase;
  private final SchedulingRepository schedulingRepository;
  private final SchedulingJpaRepository schedulingJpaRepository;
  private final SchedulingMapper schedulingMapper;

  @GetMapping
  public ResponseEntity<List<SchedulingResponse>> findAll() {
    List<SchedulingResponse> response = schedulingRepository.findAll().stream().map(SchedulingResponse::new)
        .collect(Collectors.toList());
    return ResponseEntity.ok(response);
  }

  @GetMapping("/query")
  public ResponseEntity<List<SchedulingResponse>> findByQuery(SchedulingParams params) {
    Specification<SchedulingJpaEntity> spec = SchedulingSpecification.build(params);
    List<SchedulingResponse> responses = schedulingJpaRepository.findAll(spec).stream()
        .map(schedulingMapper::toDomain)
        .map(SchedulingResponse::new)
        .collect(Collectors.toList());
    return ResponseEntity.ok(responses);
  }

  @PostMapping
  public ResponseEntity<SchedulingResponse> create(@RequestBody SchedulingCreateCommand command) {
    Scheduling scheduling = schedulingUseCase.save(command);
    SchedulingResponse response = new SchedulingResponse(scheduling);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PatchMapping("/{id}/done")
  public void done(@PathVariable UUID id) {
    SchedulingStatusDoneCommand command = new SchedulingStatusDoneCommand(id);
    schedulingUseCase.done(command);
  }

  @PatchMapping("/{id}/cancel")
  public void cancel(@PathVariable UUID id) {
    SchedulingStatusCancelCommand command = new SchedulingStatusCancelCommand(id);
    schedulingUseCase.cancel(command);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    schedulingUseCase.delete(id);
    return ResponseEntity.noContent().build();
  }

}
