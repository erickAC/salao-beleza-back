package br.com.salaobeleza.salaobeleza.infra.presentation.params;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerParams implements QueryParams {

  private UUID businessId;
  private String name;
  private String phone;
  private Boolean active;

  public Optional<String> getName() {
    return Optional.ofNullable(name).filter(s -> !s.isBlank());
  }

  public Optional<String> getPhone() {
    return Optional.ofNullable(phone).filter(s -> !s.isBlank());
  }

  public Optional<Boolean> getActive() {
    return Optional.ofNullable(active);
  }

  @Override
  public Map<String, Object> toMap() {
    Map<String, Object> map = new HashMap<>();
    getName().ifPresent(name -> map.put("name", name));
    getPhone().ifPresent(phone -> map.put("phone", phone));
    getActive().ifPresent(active -> map.put("active", active));
    return map;
  }
}
