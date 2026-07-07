package com.lao.ads.config;

import com.lao.ads.config.property.ThreadPoolProperties;
import com.lao.core.config.decorator.SecurityContextCopyingDecorator;
import com.lao.core.exception.handler.CustomAsyncExceptionHandler;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.task.DelegatingSecurityContextAsyncTaskExecutor;

/**
 * The type Executor config.
 */
@Configuration
@EnableAsync
class ThreadPoolConfiguration implements AsyncConfigurer {

  private final ThreadPoolProperties threadPoolProperties;

  ThreadPoolConfiguration(ThreadPoolProperties threadPoolProperties) {
    this.threadPoolProperties = threadPoolProperties;
    SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
  }

  /**
   * Advantage of {@link ThreadPoolTaskExecutor} <br/> <a
   * href="https://stackoverflow.com/questions/24903658/spring-threadpooltaskexecutor-vs-java-executorservice-cachedthreadpool">
   * StackOverFlow
   * </a>
   */
  @Bean
  public ThreadPoolTaskExecutor threadPoolTaskExecutor() {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(threadPoolProperties.getPool().getCoreSize());
    executor.setMaxPoolSize(threadPoolProperties.getPool().getMaxSize());
    executor.setQueueCapacity(threadPoolProperties.getPool().getQueueCapacity());
    executor.setThreadNamePrefix(threadPoolProperties.getThreadNamePrefix());
    executor.setTaskDecorator(new SecurityContextCopyingDecorator());

    executor.setWaitForTasksToCompleteOnShutdown(
        threadPoolProperties.getShutdown().isAwaitTermination()
    );
    executor.setAwaitTerminationSeconds(
        threadPoolProperties.getShutdown().getAwaitTerminationPeriod()
    );
    executor.initialize();

    return executor;
  }

  /**
   * ExecutorService with Spring Security Context included
   *
   * @return Executor
   * @see DelegatingSecurityContextAsyncTaskExecutor
   */
  @Bean
  @Primary
  public DelegatingSecurityContextAsyncTaskExecutor taskExecutor(
      @Qualifier("threadPoolTaskExecutor") ThreadPoolTaskExecutor taskExecutor
  ) {
    return new DelegatingSecurityContextAsyncTaskExecutor(taskExecutor);
  }

  /**
   * Handle exception when return void type.
   *
   * @return handler
   */
  @Override
  public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
    return new CustomAsyncExceptionHandler();
  }
}
