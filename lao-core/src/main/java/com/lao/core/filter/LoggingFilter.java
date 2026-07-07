package com.lao.core.filter;

import com.lao.core.util.StaticJsonUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

@Component
@ConditionalOnProperty(
    value = {"app.logging.request-filter.enabled"},
    havingValue = "true"
)
@Slf4j
public class LoggingFilter extends OncePerRequestFilter {

  @Override
  protected void doFilterInternal(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {
    ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(request);
    ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);
    LocalDateTime requestTime = LocalDateTime.now();
    long startTime = System.currentTimeMillis();
    filterChain.doFilter(requestWrapper, responseWrapper);
    long timeTaken = System.currentTimeMillis() - startTime;
    String jsonRequest = "Request is not JSON formatted";
    String jsonResponse = "Response is not JSON formatted";

    try {
      jsonRequest = StaticJsonUtils.prettyWrite(requestWrapper.getContentAsByteArray());
      jsonResponse = StaticJsonUtils.prettyWrite(responseWrapper.getContentAsByteArray());
    } catch (Exception e) {
      log.error("Failed to construct JSONObject");
    }

    log.info(
        """
            \n=========LOGGING FILTER=========
            REQUEST TIME:{}
            METHOD:{},
            URI:{},
            HEADERS:
            {}
            PARAMS:{},
            TAKEN:{} ms,
            PAYLOAD:
            {},
            RESPONSE STATUS: {}
            RESPONSE:
            {},
            ===========================
            """,
        requestTime,
        request.getMethod(),
        request.getRequestURI(),
        buildHeaderMap(request).toString(),
        request.getQueryString(),
        timeTaken,
        jsonRequest,
        response.getStatus(),
        jsonResponse
    );
    responseWrapper.copyBodyToResponse();
  }

  private Map<String, Object> buildHeaderMap(HttpServletRequest request) {
    val headers = new HashMap<String, Object>();
    val headerNames = request.getHeaderNames();
    if (headerNames != null) {
      while (headerNames.hasMoreElements()) {
        val headerName = headerNames.nextElement();
        headers.put(headerName, request.getHeader(headerName));
      }
    }
    return headers;
  }
}
