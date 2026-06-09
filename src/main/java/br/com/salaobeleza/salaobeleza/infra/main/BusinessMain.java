package br.com.salaobeleza.salaobeleza.infra.main;

import br.com.salaobeleza.salaobeleza.application.business.in.BusinessCreateUseCase;
import br.com.salaobeleza.salaobeleza.application.business.in.BusinessCreateUseCaseImpl;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BusinessMain {

  @Bean
  public BusinessCreateUseCase businessCreateUseCase(BusinessRepository businessRepository) {
    return new BusinessCreateUseCaseImpl(businessRepository);
  }

}
