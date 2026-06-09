package br.com.salaobeleza.salaobeleza.infra.database.service;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.service.Service;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServiceJpaEntity extends DomainEntityJpa {

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "business_id")
  private BusinessJpaEntity business;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "duration_minutes")
  private Integer durationMinutes;

  @Column(name = "price")
  private BigDecimal price;

  @Column(name = "active")
  private boolean active;

  public ServiceJpaEntity(Service service) {
    setName(service.getName());
    setDescription(service.getDescription());
    setDurationMinutes(service.getDurationMinutes());
    setPrice(service.getPrice());
    setActive(service.isActive());
  }

  public UUID getBusinessId() {
    return business.getId();
  }
}
