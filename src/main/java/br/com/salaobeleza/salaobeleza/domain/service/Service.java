package br.com.salaobeleza.salaobeleza.domain.service;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.domain.DomainEntity;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(access = AccessLevel.PUBLIC)
public class Service extends DomainEntity {

  private UUID businessId;
  private String name;
  private String description;
  private Integer durationMinutes;
  private BigDecimal price;
  private boolean active;

  public Service(ServiceBuilder builder) {
    businessId = Checker.notNull(builder.businessId, ValidationException.messsage("Empresa deve estar vinculada ao serviço"));
    update(builder);
  }

  public void update(ServiceBuilder builder) {
    Service build = builder.build();
    update(build.name, build.description, build.durationMinutes, build.price, true);
  }

  public void update(String name, String description, Integer durationMinutes, BigDecimal price, boolean active) {
    this.name = Checker.sanitizeString(name, ValidationException.messsage("Nome do serviço obrigatório"));
    this.description = Checker.sanitizeString(description, ValidationException.messsage("Descrição obrigatória"));
    this.durationMinutes = Checker.positive(durationMinutes,
        ValidationException.messsage("Tempo de duração deve ser maior que zero"));
    this.price = Checker.positive(price, ValidationException.messsage("Preço deve ser maior que zero"));
    this.active = active;
  }

  public void updateActive() {
    this.active = !this.active;
  }

}
