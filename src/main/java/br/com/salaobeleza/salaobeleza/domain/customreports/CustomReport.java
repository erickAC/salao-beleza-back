package br.com.salaobeleza.salaobeleza.domain.customreports;

import java.util.List;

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
  private List<String> columns;
  private String query;

}
