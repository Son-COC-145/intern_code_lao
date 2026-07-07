package com.lao.ads.feign.config;

import com.lao.core.config.audit.AuditUtil;
import com.lao.core.util.StringUtils;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;

@Slf4j
public class JwtTokenFeignConfig implements RequestInterceptor {

  @Bean
  public Logger.Level feignLoggerLevel() {
    return Logger.Level.FULL;
  }

  @Override
  public void apply(RequestTemplate template) {
    val currentToken = AuditUtil.getCurrentBearerJwt();
    if (StringUtils.isNotBlank(currentToken)) {
      template.header(HttpHeaders.AUTHORIZATION, currentToken);
    }
  }
}
