package com.lao.core.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class KafkaConstant {

  public static final String JWT_TOKEN_HEADER = "JWT_TOKEN";

  @UtilityClass
  public class LogTemplate {

    public static final String SENT_LOG_TEMPLATE = "Sent message: {} with offset: {}";
    public static final String RECEIVED_LOG_TEMPLATE = "Received {} message: {}";
    public static final String DLT_LOG_TEMPLATE = "Dead letter queue handler processed message: {}";
  }
}
