package com.lao.core.restful.response.wrapper;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.function.Function;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.val;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class Result<T> {

  private final T data;
  private final Object[] objects;

  public static <T> Result<T> of(final T data) {
    return new Result<>(data, null);
  }

  public static <T> Result<T> of(final T data, final Object[] objects) {
    return new Result<>(data, objects);
  }

  public static <T> Result<T> empty() {
    return new Result<>(null, null);
  }

  public <E> Result<E> map(final Function<T, E> mapper) {
    if (isEmpty()) {
      return empty();
    }
    val newContent = mapper.apply(data);
    return of(newContent, objects);
  }

  public boolean isEmpty() {
    return data == null;
  }
}
