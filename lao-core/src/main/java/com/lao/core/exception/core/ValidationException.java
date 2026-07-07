package com.lao.core.exception.core;

import com.lao.core.constant.Constant.SpecialCharacter;
import com.lao.core.constant.I18nKey;
import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {

  private final String i18nKey;
  private final String field;

  public ValidationException(String i18nKey, String field) {
    super("Validation error for key " + field);
    this.i18nKey = i18nKey;
    this.field = field;
  }

  public ValidationException(I18nKey i18nKey) {
    this.i18nKey = i18nKey.getKey();
    this.field = SpecialCharacter.BLANK;
  }
}
