package com.lao.core.config.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@RequiredArgsConstructor
class AuditingConfig {

  @Bean
  public AuditorAware<String> auditorProvider() {
    return new SpringSecurityAuditAwareImpl();
  }
}
