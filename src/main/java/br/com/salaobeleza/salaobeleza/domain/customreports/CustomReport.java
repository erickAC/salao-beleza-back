package br.com.salaobeleza.salaobeleza.domain.customreports;

import java.util.Set;

import br.com.salaobeleza.salaobeleza.domain.DomainEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CustomReport extends DomainEntity {

  private String name;
  private Set<String> columns;
  private String query;

}
