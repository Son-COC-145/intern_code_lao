package com.lao.core.service.impl;

import com.lao.core.constant.I18nKey;
import com.lao.core.service.I18nService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class I18nServiceImpl implements I18nService {

  private final ResourceBundleMessageSource messageSource;

  @Override
  public String get(String key) {
    return get(key, "");
  }

  @Override
  public String get(I18nKey errorCode) {
    return get(errorCode.getKey());
  }

  @Override
  public String get(I18nKey errorCode, Object... objects) {
    return get(errorCode.getKey(), objects);
  }

  @Override
  public String get(String key, Object... objects) {
    try {
      return messageSource.getMessage(key, objects, LocaleContextHolder.getLocale());
    } catch (NoSuchMessageException ex) {
      log.error("No message with code: {} for locale: {}", key, LocaleContextHolder.getLocale());
      return null;
    }
  }
}
