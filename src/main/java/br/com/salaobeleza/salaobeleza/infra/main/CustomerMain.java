package br.com.salaobeleza.salaobeleza.infra.main;

import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerUseCase;
import br.com.salaobeleza.salaobeleza.application.customer.in.CustomerUseCaseImpl;
import br.com.salaobeleza.salaobeleza.domain.customer.CustomerRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerMain {

  @Bean
  public CustomerUseCase customerUseCase(CustomerRepository customerRepository) {
    return new CustomerUseCaseImpl(customerRepository);
  }

}
