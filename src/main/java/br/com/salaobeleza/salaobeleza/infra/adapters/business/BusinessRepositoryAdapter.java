package br.com.salaobeleza.salaobeleza.infra.adapters.business;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaRepository;
import br.com.salaobeleza.salaobeleza.infra.mappers.BusinessMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Transactional
@RequiredArgsConstructor
public class BusinessRepositoryAdapter implements BusinessRepository {

  private final BusinessJpaRepository businessJpaRepository;
  private final BusinessMapper businessMapper;

  @Override
  public Business save(Business business) {
    BusinessJpaEntity entity = businessMapper.toJpa(business);
    entity = businessJpaRepository.save(entity);
    return businessMapper.toDomain(entity);
  }

  @Override
  public Business getById(UUID id) {
    BusinessJpaEntity entity = businessJpaRepository.getReferenceById(id);
    return toDomain(entity);
  }

  @Override
  public Optional<Business> findById(UUID id) {
    return businessJpaRepository.findById(id).map(this::toDomain);
  }

  @Override
  public List<Business> findAll() {
    return businessJpaRepository.findAll().stream().map(this::toDomain).collect(Collectors.toList());
  }

  @Override
  public void delete(UUID id) {
    businessJpaRepository.findById(id).ifPresent(businessJpaRepository::delete);
  }
  private Business toDomain(BusinessJpaEntity entity) {
    return businessMapper.toDomain(entity);
  }

}
