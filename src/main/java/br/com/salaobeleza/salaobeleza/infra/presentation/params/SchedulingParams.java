package br.com.salaobeleza.salaobeleza.infra.presentation.params;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SchedulingParams {

  private UUID serviceId;
  private String nameClient;

  public Optional<UUID> getServiceId() {
    return Optional.ofNullable(serviceId);
  }

  public Optional<String> getNameClient() {
    return Optional.ofNullable(nameClient);
  }

  public Map<String, String> toMap() {
    Map<String, String> map = new HashMap<>();
    getServiceId().ifPresent(id -> map.put("serviceId", id.toString()));
    getNameClient().ifPresent(nameClient -> map.put("nameClient", nameClient));
    return map;
  }

}
