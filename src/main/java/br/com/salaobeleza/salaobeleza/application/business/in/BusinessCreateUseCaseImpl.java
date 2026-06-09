package br.com.salaobeleza.salaobeleza.application.business.in;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessData;
import br.com.salaobeleza.salaobeleza.domain.BusinessRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BusinessCreateUseCaseImpl implements BusinessCreateUseCase {

  private final BusinessRepository businessRepository;

  @Override
  public Business create(BusinessData data) {
    Business business = new Business(data);
    return businessRepository.save(business);
  }

}
