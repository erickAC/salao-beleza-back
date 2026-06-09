package br.com.salaobeleza.salaobeleza.infra.presentation.params;

import java.util.Map;
import java.util.Optional;

import org.apache.commons.collections4.MapUtils;

public class CustomReportParams implements QueryParams {

  private String name;

  public Optional<String> getName() {
    return Optional.ofNullable(name);
  }

  @Override public Map<String, Object> toMap() {
    Map<String, Object> map = Map.of("name", name);
    return MapUtils.emptyIfNull(map);
  }
}
