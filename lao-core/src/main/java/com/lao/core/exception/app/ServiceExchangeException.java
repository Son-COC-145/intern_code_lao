package com.lao.core.exception.app;

import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.core.ApplicationException;

public class ServiceExchangeException extends ApplicationException {

  public ServiceExchangeException() {
    super(CommonErrorCode.CLIENT_EXCHANGE_ERROR);
  }

  public ServiceExchangeException(String message) {
    super(message, null, (Object) null);
  }
}
