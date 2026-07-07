package com.lao.ads.config.property;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * The type Thread Pool properties.
 */
@Getter
@Setter(AccessLevel.PACKAGE)
@Configuration
@ConfigurationProperties(prefix = "spring.task.execution")
public class ThreadPoolProperties {

  private String threadNamePrefix;
  private Pool pool;
  private Shutdown shutdown;

  @Getter
  @Setter(AccessLevel.PACKAGE)
  @Configuration
  @ConfigurationProperties(prefix = "spring.task.execution.pool")
  public static class Pool {

    private int coreSize;
    private int maxSize;
    private int queueCapacity;
  }

  @Getter
  @Setter(AccessLevel.PACKAGE)
  @Configuration
  @ConfigurationProperties(prefix = "spring.task.execution.shutdown")
  public static class Shutdown {

    private boolean awaitTermination;
    private int awaitTerminationPeriod;
  }
}
