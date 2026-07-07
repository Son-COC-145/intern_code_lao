package com.lao.core.exception.domain;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class VasException extends Exception {

  int code;

  public VasException(String message, Throwable cause, int code) {
    super(message, cause);
    this.code = code;
  }

  public VasException(int code, String message) {
    super(message);
    this.code = code;
  }

  @Override
  public String getMessage() {
    return super.getMessage();
  }
}
