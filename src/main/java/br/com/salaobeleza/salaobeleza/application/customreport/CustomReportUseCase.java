package br.com.salaobeleza.salaobeleza.application.customreport;

import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;

public interface CustomReportUseCase {

  CustomReport create(CustomReportCreateCommand command);

  CustomReport update(UUID id, CustomReportCreateCommand command);

  void delete(UUID id);

}
