package com.lao.core.exception.core;

import com.lao.core.constant.I18nKey;
import lombok.Getter;

@Getter
public class DomainException extends RuntimeException {

  private final transient I18nKey key;
  private final transient Object[] objects;
  private final transient String field;

  public DomainException(
      final I18nKey key,
      final Object... objects
  ) {
    super("Domain exception");
    this.key = key;
    this.objects = objects;
    this.field = null;
  }

  public DomainException(
      final I18nKey key,
      final String field,
      final Object... objects
  ) {
    super("Domain exception");
    this.key = key;
    this.objects = objects;
    this.field = field;
  }

  public DomainException(
      final String message,
      final I18nKey key,
      final Object... objects
  ) {
    super(message);
    this.key = key;
    this.objects = objects;
    this.field = null;
  }

  public DomainException(
      final String message,
      final String field,
      final I18nKey key,
      final Object... objects
  ) {
    super(message);
    this.key = key;
    this.objects = objects;
    this.field = field;
  }
}
