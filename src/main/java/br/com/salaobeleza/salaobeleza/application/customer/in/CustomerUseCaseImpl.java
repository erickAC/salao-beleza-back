package br.com.salaobeleza.salaobeleza.application.customer.in;

import java.util.Optional;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.domain.customer.Customer.CustomerBuilder;
import br.com.salaobeleza.salaobeleza.domain.customer.CustomerRepository;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomerUseCaseImpl implements CustomerUseCase {

  private final CustomerRepository customerRepository;

  @Override
  public Customer create(CustomerCreateCommand command) {
    CustomerBuilder builder = customerBuilder(command.getBusinessId(), command.getName(), command.getPhone(),
        command.getEmail(), command.getNotes());
    Customer customer = new Customer(builder);
    verifyExistsPhone(customer.getBusinessId(), customer.getPhone(), null);
    return customerRepository.save(customer);
  }

  @Override
  public Customer update(UUID customerId, CustomerUpdateCommand command) {
    Customer customer = customerRepository.getById(customerId);
    CustomerBuilder builder = Customer.builder()
        .businessId(customer.getBusinessId())
        .name(command.getName())
        .phone(command.getPhone())
        .email(command.getEmail())
        .notes(command.getNotes())
        .active(customer.isActive());
    customer.update(builder);
    verifyExistsPhone(customer.getBusinessId(), customer.getPhone(), customer.getId());
    return customerRepository.save(customer);
  }

  @Override
  public Customer updateActive(UUID customerId, CustomerActiveCommand command) {
    Customer customer = customerRepository.getById(customerId);
    if (command.isActive()) {
      verifyExistsPhone(customer.getBusinessId(), customer.getPhone(), customer.getId());
    }
    customer.updateActive(command.isActive());
    return customerRepository.save(customer);
  }

  @Override
  public Optional<Customer> findById(UUID customerId) {
    return customerRepository.findById(customerId);
  }

  private void verifyExistsPhone(UUID businessId, String phone, UUID excludeCustomerId) {
    if (customerRepository.existsActiveByBusinessIdAndPhone(businessId, phone, excludeCustomerId)) {
      throw ValidationException.messsage("Telefone já cadastrado para este salão");
    }
  }

  private static CustomerBuilder customerBuilder(UUID businessId, String name, String phone, String email,
      String notes) {
    return Customer.builder().businessId(businessId).name(name).phone(phone).email(email).notes(notes);
  }

}
