package com.lao.core.restful.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Identity<T> {

  private T id;

  public static <I> Identity<I> of(I id) {
    return new Identity<>(id);
  }
}
