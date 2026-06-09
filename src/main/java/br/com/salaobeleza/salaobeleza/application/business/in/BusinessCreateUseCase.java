package br.com.salaobeleza.salaobeleza.application.business.in;

import br.com.salaobeleza.salaobeleza.domain.Business;
import br.com.salaobeleza.salaobeleza.domain.BusinessData;

public interface BusinessCreateUseCase {

  Business create(BusinessData data);

}
