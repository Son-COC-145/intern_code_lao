package com.lao.core.config.property;

import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationPropertiesScan(
    basePackages = {
        "com.lao.*.config"
    }
)
public class ConfigPropertyScanner {

}
