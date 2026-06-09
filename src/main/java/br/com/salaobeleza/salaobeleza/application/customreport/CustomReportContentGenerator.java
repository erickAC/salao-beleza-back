package br.com.salaobeleza.salaobeleza.application.customreport;

import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;

public interface CustomReportContentGenerator {

  String body(CustomReport customReport);

}
