package br.com.salaobeleza.salaobeleza.application.customreport;

import java.util.UUID;

public interface CustomReportGenerateUseCase {

  public byte[] generate(UUID id);

}
