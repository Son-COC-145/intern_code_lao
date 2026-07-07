package com.lao.core.restful.response.wrapper;

import java.util.LinkedList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;

@Getter
@Builder
@AllArgsConstructor
public class ValidationDetail {

  private List<FieldError> errors;

  public static ValidationDetail empty() {
    return new ValidationDetail(null);
  }

  public static ValidationDetail of(final List<FieldError> errors) {
    return new ValidationDetail(new LinkedList<>(errors));
  }

  public static ValidationDetail of(final FieldError error) {
    return new ValidationDetail(new LinkedList<>(List.of(error)));
  }

  public void add(final FieldError error) {
    if (errors == null) {
      errors = new LinkedList<>();
    }
    errors.add(error);
  }

  public boolean isEmpty() {
    return CollectionUtils.isEmpty(errors);
  }
}
