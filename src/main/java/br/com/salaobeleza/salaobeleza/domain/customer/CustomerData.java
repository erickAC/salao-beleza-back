package br.com.salaobeleza.salaobeleza.domain.customer;

import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CustomerData {

  private UUID businessId;
  private String name;
  private String phone;
  private String email;
  private String notes;
  private boolean active = true;

}
