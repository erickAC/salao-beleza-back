package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.application.service.in.ServiceAvailabilityCommand;
import br.com.salaobeleza.salaobeleza.application.service.in.ServiceCreateCommand;
import br.com.salaobeleza.salaobeleza.application.service.in.ServiceDestroyCommand;
import br.com.salaobeleza.salaobeleza.application.service.in.ServiceUseCase;
import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.infra.database.service.ServiceJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.ServiceMapper;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.ServiceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/business/{businessId}/services")
@RequiredArgsConstructor
public class ServiceResource {

  private final ServiceUseCase serviceUseCase;
  private final ServiceMapper serviceMapper;
  private final ServiceJpaRepository serviceJpaRepository;

  @PostMapping
  public ResponseEntity<ServiceResponse> create(@PathVariable UUID businessId, @RequestBody ServiceCreateCommand command) {
      Service service = serviceUseCase.create(businessId, command);
    ServiceResponse response = serviceMapper.toResponse(service);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  public ResponseEntity<List<ServiceResponse>> findAll() {
    List<ServiceResponse> response = serviceJpaRepository.findAll().stream()
        .map(serviceMapper::toResponse).collect(Collectors.toList());
    return ResponseEntity.ok(response);
  }

  @GetMapping("/{serviceId}")
  public ResponseEntity<ServiceResponse> findById(@PathVariable UUID businessId, @PathVariable UUID serviceId) {
    return serviceJpaRepository.findById(serviceId).map(serviceMapper::toResponse).map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PutMapping("/{serviceId}")
  public ResponseEntity<ServiceResponse> update(@PathVariable UUID serviceId, @RequestBody ServiceCreateCommand command) {
    return ResponseEntity.ok(
        serviceMapper.toResponse(serviceUseCase.update(serviceId, command)));
  }

  @PutMapping("/{serviceId}/availability")
  public ResponseEntity<ServiceResponse> updateAvailability(@PathVariable UUID businessId, @PathVariable UUID serviceId,
      @RequestBody List<ServiceAvailabilityCommand>commands) {
    return ResponseEntity.ok(
        serviceMapper.toResponse(serviceUseCase.updateAvailability(businessId, serviceId, commands)));
  }

  @PatchMapping("/{serviceId}/active")
  public ResponseEntity<ServiceResponse> updateActive(@PathVariable UUID serviceId) {
    return ResponseEntity.ok(serviceMapper.toResponse(serviceUseCase.updateActive(serviceId)));
  }

  @DeleteMapping("/{serviceId}")
  public void delete(@PathVariable UUID serviceId) {
    ServiceDestroyCommand command = new ServiceDestroyCommand(serviceId);
    serviceUseCase.delete(command);
  }

}
