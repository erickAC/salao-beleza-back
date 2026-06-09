package br.com.salaobeleza.salaobeleza.infra.adapters.customreports;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import br.com.salaobeleza.salaobeleza.application.customreport.CustomReportContentGenerator;
import br.com.salaobeleza.salaobeleza.domain.customreports.CustomReport;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomReportContentGeneratorAdapter implements CustomReportContentGenerator {

  private final EntityManager em;

  @SuppressWarnings("unchecked")
  @Override
  public String body(CustomReport customReport) {
    String query = customReport.getQuery();
    List<Object> datas = (List<Object>) em.createNativeQuery(query).getResultList().stream()
        .collect(Collectors.toUnmodifiableList());
    return mount(datas);
  }

  private String mount(List<Object> datas) {
    StringBuilder sb = new StringBuilder();
    datas.forEach(line -> {
      Object[] lineArray = (Object[]) line;
      Iterator<Object> iterator = Stream.of(lineArray).iterator();
      iterator.forEachRemaining(object -> sb.append(object).append(";"));
      sb.append("\n");
    });
    return sb.toString();
  }

}
