package com.lao.ads.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum EnvironmentTypeEnum {
  DEV("DEV"),
  PRODUCTION("PRODUCTION");


  private final String value;

  EnvironmentTypeEnum(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }
}
