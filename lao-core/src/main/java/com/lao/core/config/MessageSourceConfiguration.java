package com.lao.core.config;

import java.util.Locale;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

@Slf4j
@Configuration
public class MessageSourceConfiguration {

  @Bean
  @Primary
  public ResourceBundleMessageSource messageSource() {
    log.info("=== DEFAULT RESOURCE LOCALE: {} ===", Locale.getDefault());
    ResourceBundleMessageSource rs = new ResourceBundleMessageSource();
    rs.setBasenames(
        "messages",
        "core_message",
        "ValidationMessages",
        "lang"
    );
    rs.setDefaultEncoding("UTF-8");
    rs.setUseCodeAsDefaultMessage(false);
    return rs;
  }

  @Bean
  public LocaleResolver localeResolver() {
    SessionLocaleResolver localeResolver = new SessionLocaleResolver();
    localeResolver.setDefaultLocale(Locale.forLanguageTag("vi"));
    return localeResolver;
  }
}
