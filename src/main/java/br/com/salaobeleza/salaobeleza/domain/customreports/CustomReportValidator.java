package br.com.salaobeleza.salaobeleza.domain.customreports;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import br.com.salaobeleza.salaobeleza.domain.Validator;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.shared.Checker;

public class CustomReportValidator implements Validator<CustomReport> {

  private static final Set<String> FORBIDDEN = Set.of("insert", "update", "delete", "drop", "truncate", "alter",
      "create", "grant", "revoke");

  @Override
  public CustomReport validate(CustomReport customReport) {
    final String query = customReport.getQuery().toLowerCase();
    if (query.contains(";")) {
      throw ValidationException.messsage("Apenas uma instrução SQL é permitida");
    }
    if (!query.startsWith("select")) {
      throw ValidationException.messsage("A instrução deve ser um SELECT");
    }
    final List<String> queryList = Arrays.asList(query.split(" "));
    validateCommands(queryList);
    validateColumns(customReport.getColumns());
    return customReport;
  }

  private void validateCommands(List<String> queryCommands) {
    boolean isForbidden = FORBIDDEN.stream().anyMatch(queryCommands::contains);
    if (isForbidden) {
      throw ValidationException.messsage("Instrução não permitida, a consulta deve ser um DQL(SELECT)");
    }
  }

  private void validateColumns(List<String> columns) {
    int totalColumns = columns.size();
    Checker.positive(totalColumns, ValidationException.messsage("A consulta deve retornar pelo menos uma coluna"));
  }

}
