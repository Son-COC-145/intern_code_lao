package com.lao.core.restful.response.wrapper;

import com.lao.core.constant.I18nKey;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.With;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Setter
public class FieldError {

  private String field;
  private I18nKey key;
  private Object[] objects;

  @With
  private Object extraData;

  public static FieldError of(final FieldError err) {
    return FieldError.builder()
        .field(err.field)
        .key(err.getKey())
        .objects(err.getObjects())
        .extraData(null)
        .build();
  }

  public static FieldError of(
      final String field,
      final I18nKey key,
      final Object... objects
  ) {
    return FieldError.builder()
        .field(field)
        .key(key)
        .objects(objects)
        .extraData(null)
        .build();
  }

  public static FieldError of(
      final String field,
      final Object extraData,
      final I18nKey key,
      final Object... objects) {
    return FieldError.builder()
        .field(field)
        .extraData(extraData)
        .key(key)
        .objects(objects)
        .build();
  }

  public static FieldError of(
      final String field,
      final I18nKey key,
      final Object extraData
  ) {
    return FieldError.builder()
        .field(field)
        .extraData(extraData)
        .key(key)
        .objects(null)
        .build();
  }
}
