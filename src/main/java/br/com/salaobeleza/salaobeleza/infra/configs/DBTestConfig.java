package br.com.salaobeleza.salaobeleza.infra.configs;

import java.util.UUID;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DBTestConfig implements ApplicationRunner {

  private final EntityManager em;

  @Transactional
  @Override
  public void run(ApplicationArguments args) throws Exception {
    UUID businessId = UUID.fromString("b2d13bdb-8ec2-40c9-9ecb-33d1bac69a72");
    String query = "INSERT INTO business(id, name, address, city, district, postal_code, number) VALUES (?, ?, ?, ?, ?, ?, ?)"
        + " ON CONFLICT (id) DO NOTHING";
    em.createNativeQuery(query).setParameter(1, businessId)
        .setParameter(2, "CorteDev")
        .setParameter(3, "Avenida Santo Antonio")
        .setParameter(4, "Marilia")
        .setParameter(5, "Centro")
        .setParameter(6, "17500070")
        .setParameter(7, "448").executeUpdate();
  }
}
