package br.com.salaobeleza.salaobeleza.infra.database.common;

import java.util.UUID;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class DomainEntityJpa {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

}
