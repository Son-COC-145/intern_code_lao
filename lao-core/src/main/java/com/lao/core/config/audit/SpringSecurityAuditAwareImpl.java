package com.lao.core.config.audit;

import java.util.Optional;
import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;

class SpringSecurityAuditAwareImpl implements AuditorAware<String> {

  @NonNull
  @Override
  public Optional<String> getCurrentAuditor() {
    return AuditUtil.findCurrentAuditor();
  }
}
