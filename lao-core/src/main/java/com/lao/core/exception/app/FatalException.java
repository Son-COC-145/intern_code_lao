package com.lao.core.exception.app;

import com.lao.core.constant.I18nKey;
import com.lao.core.exception.core.ApplicationException;
import lombok.Builder;
import lombok.Getter;

@Getter
public class FatalException extends ApplicationException {

  @Builder
  public FatalException(
      I18nKey errorCode,
      Object... data
  ) {
    super(errorCode, data);
  }
}
