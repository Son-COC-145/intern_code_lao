package com.lao.core.dto;

import java.util.function.Supplier;
import lombok.val;

public interface IResult<T> {

  T data();

  boolean succeed();

  boolean error();

  Throwable exception();

  static <K> IResult<K> of(final Supplier<K> supplier) {
    if (supplier == null) {
      return ResultImpl.error(new NullPointerException("Supplier is null"));
    }

    try {
      val data = supplier.get();
      return ResultImpl.success(data);
    } catch (Exception ex) {
      return ResultImpl.error(ex);
    }
  }
}
