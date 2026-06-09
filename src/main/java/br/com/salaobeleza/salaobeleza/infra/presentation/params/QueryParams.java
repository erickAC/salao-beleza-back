package br.com.salaobeleza.salaobeleza.infra.presentation.params;

import java.util.Collections;
import java.util.Map;

public interface QueryParams {

  default Map<String, Object> toMap() {
    return Collections.emptyMap();
  }

}
