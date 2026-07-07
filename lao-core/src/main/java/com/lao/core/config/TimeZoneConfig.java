package com.lao.core.config;

import jakarta.annotation.PostConstruct;
import java.util.TimeZone;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class TimeZoneConfig {

  @PostConstruct
  void setDefaultTimeZone() {
//    TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
//    log.info("****************** SET DEFAULT TIME ZONE ASIA******************");
  }
}
