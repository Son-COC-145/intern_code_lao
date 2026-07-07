package com.lao.core.exception.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FieldEphrException extends RuntimeException {
  private final String i18nKey;
  private final int code;
  private final Object fields;
  private final String messageCustom;

  // Constructor cho exception
  public FieldEphrException(String i18nKey, int code, String messageCustom,   Object fields) {
    super("Validation for code " + code);
    this.i18nKey = i18nKey;
    this.code = code;
    this.messageCustom=messageCustom;
    this.fields = fields;
  }

  // Phương thức lấy message
  @Override
  public String getMessage() {
    return super.getMessage();
  }
}