package com.lao.core.exception.handler;

import java.lang.reflect.Method;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;

@Slf4j
public class CustomAsyncExceptionHandler implements AsyncUncaughtExceptionHandler {

  /**
   * Handle the given uncaught exception thrown from an asynchronous method.
   *
   * @param ex     the exception thrown from the asynchronous method
   * @param method the asynchronous method
   * @param params the parameters used to invoke the method
   */
  @Override
  public void handleUncaughtException(
      @NonNull final Throwable ex,
      final Method method,
      final Object... params
  ) {
    log.error("Method name - {}", method.getName());
    log.error("Exception message - {}", ex.getMessage(), ex);
    for (Object param : params) {
      log.error("Parameter value - {}", param);
    }
  }
}
