package br.com.salaobeleza.salaobeleza.infra.adapters.customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.domain.customer.Customer;
import br.com.salaobeleza.salaobeleza.domain.customer.CustomerRepository;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.customer.CustomerJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.CustomerMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Transactional
@RequiredArgsConstructor
public class CustomerRepositoryAdapter implements CustomerRepository {

  private final CustomerJpaRepository customerJpaRepository;
  private final CustomerMapper customerMapper;

  @Override
  public Customer save(Customer customer) {
    CustomerJpaEntity entity = customerJpaRepository.save(customerMapper.toJpa(customer));
    return customerMapper.toDomain(entity);
  }

  @Override
  public Customer getById(UUID id) {
    return customerMapper.toDomain(customerJpaRepository.getReferenceById(id));
  }

  @Override
  public Optional<Customer> findById(UUID id) {
    return customerJpaRepository.findById(id).map(customerMapper::toDomain);
  }

  @Override
  public List<Customer> findAll() {
    return customerJpaRepository.findAll().stream().map(customerMapper::toDomain).collect(Collectors.toList());
  }

  @Override
  public boolean existsActiveByBusinessIdAndPhone(UUID businessId, String phone, UUID excludeCustomerId) {
    if (excludeCustomerId == null) {
      return customerJpaRepository.existsByBusiness_IdAndPhoneAndActiveTrue(businessId, phone);
    }
    return customerJpaRepository.existsByBusiness_IdAndPhoneAndActiveTrueAndIdNot(businessId, phone, excludeCustomerId);
  }

  @Override
  public void delete(UUID id) {
    customerJpaRepository.findById(id).ifPresent(customerJpaRepository::delete);
  }

}
