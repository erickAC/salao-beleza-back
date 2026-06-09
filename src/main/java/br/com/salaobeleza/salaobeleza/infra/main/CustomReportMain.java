package br.com.salaobeleza.salaobeleza.infra.main;

import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportContentGenerator;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportGenerateUseCase;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportGenerateUseCaseImpl;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportUseCase;
import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportUseCaseImpl;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomReportMain {

  @Bean
  public CustomReportUseCase customReportUseCase(CustomReportRepository customReportRepository) {
    return new CustomReportUseCaseImpl(customReportRepository);
  }

  @Bean
  public CustomReportGenerateUseCase customReportGenerateUseCase(CustomReportRepository customReportRepository, CustomReportContentGenerator customReportContentGenerator) {
    return new CustomReportGenerateUseCaseImpl(customReportRepository, customReportContentGenerator);
  }

}
