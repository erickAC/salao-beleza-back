package br.com.salaobeleza.salaobeleza.application.customreport;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomReportCreateCommand {

  private String name;
  private String query;
  private String columns;

}
