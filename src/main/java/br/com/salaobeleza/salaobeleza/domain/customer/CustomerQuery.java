package br.com.salaobeleza.salaobeleza.domain.customer;

import java.util.Optional;
import java.util.UUID;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CustomerQuery {

  private final UUID businessId;
  private final Optional<String> name;
  private final Optional<String> phone;
  private final Optional<Boolean> active;

}
