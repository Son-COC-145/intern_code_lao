package com.lao.core.service;

import com.lao.core.constant.I18nKey;

public interface I18nService {

  String get(String key);

  String get(I18nKey errorCode);

  String get(I18nKey errorCode, Object... objects);

  String get(String key, Object... objects);
}
