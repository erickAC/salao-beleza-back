package br.com.salaobeleza.salaobeleza.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DomainEntityRepository<E extends DomainEntity> {

  E save(E e);

  E getById(UUID id);

  Optional<E> findById(UUID id);

  List<E> findAll();

  void delete(UUID id);

}
