package com.lao.ads.feign.config;

import feign.Logger.Level;
import org.springframework.context.annotation.Bean;

public class FeignDebugConfig {

  @Bean
  public Level feignLoggerLevel() {
    return Level.FULL;
  }
}
