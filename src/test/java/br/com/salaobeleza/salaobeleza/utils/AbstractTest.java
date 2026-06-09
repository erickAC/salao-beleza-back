package br.com.salaobeleza.salaobeleza.utils;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
@Transactional
public abstract class AbstractTest {

  private static final GenericContainer<?> postgres = new GenericContainer<>("postgres:latest");

  @Autowired
  private EntityManager em;

  public Object save(Object entity) {
    em.persist(entity);
    em.flush();
    return em.getReference(entity);
  }

  public void flush() {
    em.flush();
  }

}
