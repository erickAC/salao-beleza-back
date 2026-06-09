package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.application.business.in.BusinessCreateCommand;
import br.com.salaobeleza.salaobeleza.application.business.in.BusinessCreateUseCase;
import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessData;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.BusinessMapper;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.BusinessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/business")
@RequiredArgsConstructor
public class BusinessResource {

  private final BusinessMapper businessMapper = new BusinessMapper();
  private final BusinessCreateUseCase businessCreateUseCase;
  private final BusinessRepository businessRepository;

  @GetMapping
  public ResponseEntity<List<BusinessResponse>> findAll() {
    List<BusinessResponse> business = businessRepository.findAll().stream()
        .map(businessMapper::toResponse).collect(Collectors.toList());
    return ResponseEntity.ok(business);
  }

  @GetMapping("/{id}")
  public ResponseEntity<BusinessResponse> getById(@PathVariable UUID id) {
    return businessRepository.findById(id).map(BusinessResponse::new).map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Business> create(@RequestBody BusinessCreateCommand command) {
    BusinessData data = businessMapper.data(command);
    Business business = businessCreateUseCase.create(data);
    return ResponseEntity.status(HttpStatus.CREATED).body(business);
  }

}
