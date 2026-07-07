package com.lao.ads.filter;

import io.opentelemetry.api.trace.Span;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Instant;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
@Order(1)
@Configuration
@RequiredArgsConstructor
public class TraceFilter extends OncePerRequestFilter {

  private static final String REQUEST_ID_HEADER = "x-correlation-id";
  private static final String REQUEST_HEALTH_CHECK = "actuator/health";

  @Override
  protected void doFilterInternal(
      final HttpServletRequest request,
      @NonNull final HttpServletResponse response,
      @NonNull final FilterChain filterChain
  ) throws ServletException, IOException {
    val requestId = StringUtils.getIfBlank(
        request.getHeader(REQUEST_ID_HEADER),
        () -> Span.current().getSpanContext().getTraceId()
    );
    MDC.put("start.time", String.valueOf(Instant.now()));
    try (val ignored = MDC.putCloseable("request.id", requestId)) {
      if (!buildFullUrl(request).contains(REQUEST_HEALTH_CHECK)) {
        log.info("Receive {}: {}", request.getMethod(), buildFullUrl(request));
      }
      response.addHeader(REQUEST_ID_HEADER, requestId);
      filterChain.doFilter(request, response);
    }
  }

  private String buildFullUrl(final HttpServletRequest request) {
    return request.getRequestURL() +
        Optional.ofNullable(request.getQueryString()).map(q -> "?" + q).orElse(StringUtils.EMPTY);
  }
}
