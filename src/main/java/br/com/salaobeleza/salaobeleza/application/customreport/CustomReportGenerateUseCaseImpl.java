package br.com.salaobeleza.salaobeleza.application.customreport;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomReportGenerateUseCaseImpl implements CustomReportGenerateUseCase{

  private final CustomReportRepository customReportRepository;
  private final CustomReportContentGenerator customReportContentGenerator;

  @Override
  public byte[] generate(UUID id) {
    CustomReport customReport = customReportRepository.getById(id);
    return generate(customReport).getBytes(StandardCharsets.UTF_8);
  }

  private String generate(CustomReport customReport) {
    String header = String.join(",", customReport.getColumns()).concat("\n");
    String content = customReportContentGenerator.body(customReport);
    return header.concat(content);
  }

}

