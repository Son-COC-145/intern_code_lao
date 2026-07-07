package com.lao.core.config.decorator;

import java.util.Map;
import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

/**
 * Lookup <a
 * href="https://stackoverflow.com/questions/5246428/spring-security-and-async-authenticated-users-mixed-up">
 * Spring Security and @Async (Authenticated Users mixed up)
 * </a>
 */
public class SecurityContextCopyingDecorator implements TaskDecorator {

  @NonNull
  @Override
  public Runnable decorate(@NonNull Runnable runnable) {
    // Store context in variables which will be bound to the executor thread
    RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
    SecurityContext securityContext = SecurityContextHolder.getContext();
    Map<String, String> mdcContextMap = MDC.getCopyOfContextMap();
    return () -> { // code runs inside executor thread and binds context
      try {
        if (requestAttributes != null) {
          RequestContextHolder.setRequestAttributes(requestAttributes);
        }
        if (securityContext != null) {
          SecurityContextHolder.setContext(securityContext);
        }
        if (mdcContextMap != null) {
          MDC.setContextMap(mdcContextMap);
        }
        runnable.run();
      } finally {
        MDC.clear();
        RequestContextHolder.resetRequestAttributes();
        SecurityContextHolder.clearContext();
      }
    };
  }
}
