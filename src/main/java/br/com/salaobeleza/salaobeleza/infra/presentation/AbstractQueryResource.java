package br.com.salaobeleza.salaobeleza.infra.presentation;

import java.util.List;
import java.util.UUID;

import br.com.salaobeleza.salaobeleza.infra.presentation.params.QueryParams;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

public abstract class AbstractQueryResource<T, R extends JpaRepository<T, UUID> & JpaSpecificationExecutor<T>, P extends QueryParams> {

  public abstract R repository();

  public Specification<T> specification(P params) {
    return Specification.unrestricted();
  }

  @GetMapping
  public ResponseEntity<List<T>> findAll(@ModelAttribute P params) {
    List<T> all = repository().findAll(specification(params));
    return ResponseEntity.ok(all);
  }

  @GetMapping("/{id}")
  public ResponseEntity<T> findById(@PathVariable UUID id) {
    return repository().findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }

}
