package com.lao.ads.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import com.lao.core.constant.I18nKey;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.NonNull;

import java.util.stream.Stream;

@RequiredArgsConstructor
public enum ErrorCode implements I18nKey {
  SUCCESS("MSG0000"),
  INVALID_PERMISSION("MSG0001"),
  VALIDATION_ERROR("MSG0002"),
  INVALID_FORMAT("MSG0003"),
  NOT_FOUND("MSG0004"),
  NOT_NULL("MSG0005"),
  ///// COMMON ERRORS /////
  RESOURCE_ID_NOT_FOUND("error.common.resource-not-found"),
  RESOURCE_NOT_FOUND("error.common.url-not-found"),
  INVALID_PARAMETER("error.common.invalid-parameter"),
  UNRECOGNIZED_FIELD("field.error.unrecognized-field"),
  CLIENT_EXCHANGE_ERROR("error.common.client-exchange-error"),
  MISSING_PARAMETER("error.common.missing-parameter"),
  EXISTS_LOG_LISTENING("error.common.exists.log.listening"),
  INVALID_START_AND_END_DATE("error.common.invalid-start-and-end-date"),
  NO_DATA_FOUND("MSG0010"),
  ///// FATAL ERRORS /////
  SOMETHING_WENT_WRONG("error.fatal.something-went-wrong")
  ;


  private final String value;

  @NonNull
  public static ErrorCode of(String errorCode) {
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
