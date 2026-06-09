package br.com.salaobeleza.salaobeleza.infra.main;

import br.com.salaobeleza.salaobeleza.application.service.in.ServiceUseCase;
import br.com.salaobeleza.salaobeleza.application.service.in.ServiceUseCaseImpl;
import br.com.salaobeleza.salaobeleza.domain.service.ServiceRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceMain {

  @Bean
  public ServiceUseCase serviceUseCase(ServiceRepository serviceRepository) {
    return new ServiceUseCaseImpl(serviceRepository);
  }
}
