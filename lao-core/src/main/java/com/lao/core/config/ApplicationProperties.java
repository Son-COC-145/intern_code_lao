package com.lao.core.config;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter(AccessLevel.PACKAGE)
@Configuration
public class ApplicationProperties {

  @Value("${application.name}")
  private String name;

  @Value("${application.version}")
  private String version;

  @Value("${application.allow-unicode}")
  private boolean allowUnicode;
}
