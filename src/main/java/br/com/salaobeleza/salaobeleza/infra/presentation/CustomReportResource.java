package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportCreateCommand;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportGenerateUseCase;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportUseCase;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpa;
import br.com.salaobeleza.salaobeleza.infra.database.customreports.CustomReportJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.presentation.params.CustomReportParams;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
public class CustomReportResource
    extends AbstractQueryResource<CustomReportJpa, CustomReportJpaRepository, CustomReportParams> {

  private final CustomReportUseCase customReportUseCase;
  private final CustomReportJpaRepository customReportJpaRepository;
  private final CustomReportGenerateUseCase customReportGenerateUseCase;

  @Override
  public CustomReportJpaRepository repository() {
    return customReportJpaRepository;
  }

  @PostMapping
  public ResponseEntity<CustomReport> save(@RequestBody CustomReportCreateCommand command) {
    CustomReport customReport = customReportUseCase.create(command);
    return ResponseEntity.status(HttpStatus.CREATED).body(customReport);
  }

  @GetMapping("/{id}/file")
  public ResponseEntity<byte[]> download(@PathVariable UUID id) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
    headers.setContentDispositionFormData("attachment", "relatorio.csv");
    byte[] bytes = customReportGenerateUseCase.generate(id);
    return ResponseEntity.ok().headers(headers).body(bytes);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable UUID id) {
    customReportUseCase.delete(id);
  }

  @PutMapping("/{id}")
  public ResponseEntity<CustomReport> update(@PathVariable UUID id, @RequestBody CustomReportCreateCommand command) {
    CustomReport customReport = customReportUseCase.update(id, command);
    return ResponseEntity.ok(customReport);
  }

}