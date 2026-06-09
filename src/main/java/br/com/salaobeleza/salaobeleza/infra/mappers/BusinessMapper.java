package br.com.salaobeleza.salaobeleza.infra.mappers;

import br.com.salaobeleza.salaobeleza.application.business.in.BusinessCreateCommand;
import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessData;
import br.com.salaobeleza.salaobeleza.infra.database.business.BusinessJpaEntity;
import br.com.salaobeleza.salaobeleza.infra.presentation.response.BusinessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BusinessMapper {

  public BusinessData data(BusinessCreateCommand command) {
    BusinessData data = new BusinessData();
    data.setName(data.getName());
    data.setAddress(command.getAddress());
    return data;
  }

  public Business toDomain(BusinessJpaEntity entity) {
    Business business = new Business();
    business.setId(entity.getId());
    business.setName(entity.getName());
    business.setAddress(AddressMapper.toValueObject(entity.getAddress()));
    return business;
  }

  public BusinessJpaEntity toJpa(Business business) {
    return new BusinessJpaEntity(business);
  }

  public BusinessResponse toResponse(Business business) {
    return new BusinessResponse(business);
  }

}
