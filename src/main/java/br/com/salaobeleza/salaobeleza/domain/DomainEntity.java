package br.com.salaobeleza.salaobeleza.domain;

import java.util.UUID;

public abstract class DomainEntity {

  private UUID id;

  public DomainEntity() {
    this.id = UUID.randomUUID();
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }
}
