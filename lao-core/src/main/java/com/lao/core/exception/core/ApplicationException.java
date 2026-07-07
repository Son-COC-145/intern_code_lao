package com.lao.core.exception.core;

import com.lao.core.constant.I18nKey;
import lombok.Getter;

@Getter
public class ApplicationException extends RuntimeException {

  private final transient I18nKey key;
  private final transient Object[] objects;

  protected ApplicationException(
      final I18nKey key,
      final Object... objects
  ) {
    super("Application exception");
    this.key = key;
    this.objects = objects;
  }

  protected ApplicationException(
      final String message,
      final I18nKey key,
      final Object... objects
  ) {
    super(message);
    this.key = key;
    this.objects = objects;
  }
}
