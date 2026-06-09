package br.com.salaobeleza.salaobeleza.infra.main;

import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingUseCase;
import br.com.salaobeleza.salaobeleza.application.scheduling.SchedulingUseCaseImpl;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import br.com.salaobeleza.salaobeleza.domain.scheduling.SchedulingRepository;
import br.com.salaobeleza.salaobeleza.domain.service.ServiceRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SchedulingMain {

  @Bean
  public SchedulingUseCase schedulingUseCase(SchedulingRepository schedulingRepository, ServiceRepository serviceRepository, BusinessRepository businessRepository) {
    return new SchedulingUseCaseImpl(schedulingRepository, serviceRepository, businessRepository);
  }

}

