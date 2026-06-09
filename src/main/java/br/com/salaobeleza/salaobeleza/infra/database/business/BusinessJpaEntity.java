package br.com.salaobeleza.salaobeleza.infra.database.business;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.infra.database.common.AddressJpa;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "business")
@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor(force = true)
public class BusinessJpaEntity extends DomainEntityJpa {

  private String name;
  @Embedded
  private AddressJpa address;

  public BusinessJpaEntity(Business business) {
    super();
    this.name = business.getName();
    this.address = new AddressJpa(business.getAddress());
  }

}
