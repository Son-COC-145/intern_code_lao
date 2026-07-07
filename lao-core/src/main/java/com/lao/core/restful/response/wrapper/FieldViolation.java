package com.lao.core.restful.response.wrapper;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * The type Field violation.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class FieldViolation {

  private String field;
  private String description;
  private Object extraData;

  public static FieldViolation of(final String field, final String description) {
    return new FieldViolation(field, description, null);
  }

  public static FieldViolation of(
      final String field,
      final String description,
      final Object extraData) {
    return new FieldViolation(field, description, extraData);
  }
}
