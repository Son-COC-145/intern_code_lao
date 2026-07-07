package com.lao.ads;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = "com.lao")
@EnableScheduling
@EntityScan(basePackages = "com.lao.ads.entity")
public class LaoAdsApplication {
  public static void main(String[] args) {
    SpringApplication.run(LaoAdsApplication.class, args);
  }
}
