package com.xdj.ainocodeapp.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author: DJ
 * @date: 2025-11-30  22:02
 * @description:
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "quanta.system")
public class SystemConfig {
    Boolean debug;
}
