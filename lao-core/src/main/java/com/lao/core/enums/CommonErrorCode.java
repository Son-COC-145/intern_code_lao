package com.lao.core.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import com.lao.core.constant.I18nKey;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.NonNull;

@RequiredArgsConstructor
public enum CommonErrorCode implements I18nKey {

  SUCCESS("MSG0000"),
  INVALID_PERMISSION("MSG0001"),
  VALIDATION_ERROR("MSG0002"),
  INVALID_FORMAT("MSG0003"),
  NOT_FOUND("MSG0004"),
  INVALID_CATEGORY("MSG0005"),
  ///// COMMON ERRORS /////
  RESOURCE_ID_NOT_FOUND("error.common.resource-not-found"),
  RESOURCE_NOT_FOUND("error.common.url-not-found"),
  INVALID_PARAMETER("error.common.invalid-parameter"),
  UNRECOGNIZED_FIELD("field.error.unrecognized-field"),
  CLIENT_EXCHANGE_ERROR("error.common.client-exchange-error"),
  MISSING_PARAMETER("error.common.missing-parameter"),
  UNAUTHORIZED("error.common.unauthorized"),
  TOKEN_EXPIRED("error.common.token-expired"),
  ///// FATAL ERRORS /////
  SOMETHING_WENT_WRONG("error.fatal.something-went-wrong"),
  ;

  private final String value;

  @NonNull
  public static CommonErrorCode of(String errorCode) {
    return Stream.of(values())
        .filter(s -> StringUtils.equals(s.getValue(), errorCode))
        .findFirst()
        .orElseThrow(
            () -> new IllegalArgumentException(String.format("Invalid ErrorCode: %s", errorCode))
        );
  }

  @JsonValue
  public String getValue() {
    return this.value;
  }

  @Override
  public String toString() {
    return this.value;
  }

  @Override
  public String getKey() {
    return value;
  }
}
