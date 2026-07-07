package com.lao.core.config.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.restful.response.wrapper.BaseResponse;
import com.lao.core.service.I18nService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.LocaleResolver;

/**
 * <h3>REF</h3>
 * <a
 * href="https://stackoverflow.com/questions/76396564/how-to-take-body-of-httpservletresponse-returned-by-one-authenticationentrypoint">
 * httpservletresponse-returned-by-one-authenticationentrypoint
 * </a>
 */
@Slf4j
@Component
@DependsOn(value = "localeResolver")
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

  private final ObjectMapper objectMapper;
  private final I18nService i18nService;
  private final LocaleResolver localeResolver;

  private final JwtTokenProvider jwtTokenProvider;

  @Override
  public void commence(
      final HttpServletRequest request,
      final HttpServletResponse response,
      final AuthenticationException authException
  ) throws IOException {
    log.error("Responding with unauthorized error. Message - {}", authException.getMessage());

    localeResolver.setLocale(request, response, Locale.forLanguageTag("vi"));

    BaseResponse<Void> errorResponse = new BaseResponse<>();

    if (checkTokenExpired(request)) {
      errorResponse.getMetadata().setMessage(i18nService.get(CommonErrorCode.TOKEN_EXPIRED));
      response.setContentType(MediaType.APPLICATION_JSON_VALUE);
      response.setStatus(HttpServletResponse.SC_FORBIDDEN);
      response.setCharacterEncoding("UTF-8");
      response.getWriter().write(this.objectMapper.writeValueAsString(errorResponse));
      return;
    }

    errorResponse.getMetadata().setMessage(i18nService.get(CommonErrorCode.UNAUTHORIZED));
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    response.setCharacterEncoding("UTF-8");
    response.getWriter().write(this.objectMapper.writeValueAsString(errorResponse));
  }

  private boolean checkTokenExpired(final HttpServletRequest request) {
    String jwt = jwtTokenProvider.resolveToken(request);
    return jwtTokenProvider.checkTokenExpiration(jwt);
  }
}
