package com.lao.ads.config.property;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * <h3>References</h3>
 * <p>
 * <a
 * href="https://docs.spring.io/spring-boot/reference/features/external-config.html#features.external-config.files">
 * Spring Boot Documentation: External Config # Features External Config Files
 * </a>
 * </p>
 * <p>
 * <a href="https://www.baeldung.com/properties-with-spring">
 * Baeldung: Properties with Spring
 * </a>
 * </p>
 */
@Configuration
@PropertySource(value = "classpath:git.properties", ignoreResourceNotFound = true)
public class GitPropertySourcesPlaceholderConfigurer {

}
