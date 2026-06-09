package br.com.salaobeleza.salaobeleza.application.customreport;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportRepository;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReportValidator;
import br.com.salaobeleza.salaobeleza.domain.exception.ValidationException;
import br.com.salaobeleza.salaobeleza.shared.Checker;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.ListUtils;

@RequiredArgsConstructor
public class CustomReportUseCaseImpl implements CustomReportUseCase {

  private final CustomReportRepository customReportRepository;
  private final CustomReportValidator validator = new CustomReportValidator();

  @Override
  public CustomReport create(CustomReportCreateCommand command) {
    CustomReport customReport = buildCustomReport(command);
    validate(customReport);
    return customReportRepository.save(customReport);
  }

  @Override
  public CustomReport update(UUID id, CustomReportCreateCommand command) {
    CustomReport customReport = buildCustomReport(command);
    customReport.setId(id);
    validate(customReport);
    return customReportRepository.save(customReport);
  }

  private CustomReport buildCustomReport(CustomReportCreateCommand command) {
    List<String> columns = resolveColumns(command.getColumns());
    return new CustomReport(command.getName(), columns, command.getQuery());
  }

  private void validate(CustomReport customReport) {
    validator.validate(customReport);
  }

  @Override
  public void delete(UUID id) {
    customReportRepository.delete(id);
  }

  private List<String> resolveColumns(String columns) {
    columns = Checker.sanitizeString(columns, ValidationException.messsage("Deve contem pelo menos uma coluna"));
    String[] columnsArray = columns.split(";");
    List<String> columnsList = Stream.of(columnsArray).collect(Collectors.toList());
    return ListUtils.emptyIfNull(columnsList);
  }
}
