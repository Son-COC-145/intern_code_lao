package com.lao.core.exception.core;

import com.lao.core.constant.Constant.SpecialCharacter;
import com.lao.core.constant.I18nKey;
import lombok.Getter;

/**
 * Dùng trong trường hợp người điều kiện kiên quyê.
 *
 * @author Duydq
 */
@Getter
public class PreconditionException extends RuntimeException {

  private final String i18nKey;
  private final String field;

  public PreconditionException(String i18nKey, String field) {
    super("Validation error for key " + field);
    this.i18nKey = i18nKey;
    this.field = field;
  }

  public PreconditionException(I18nKey i18nKey) {
    this.i18nKey = i18nKey.getKey();
    this.field = SpecialCharacter.BLANK;
  }
}
