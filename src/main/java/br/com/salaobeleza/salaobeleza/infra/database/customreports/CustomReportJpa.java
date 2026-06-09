package br.com.salaobeleza.salaobeleza.infra.database.customreports;

import java.util.List;

import br.com.salaobeleza.salaobeleza.infra.database.common.DomainEntityJpa;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "custom_report")
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomReportJpa extends DomainEntityJpa {

  private String name;
  @JdbcTypeCode(SqlTypes.JSON)
  @Column(name = "columns", columnDefinition = "jsonb")
  private List<String> columns;
  private String query;

}
