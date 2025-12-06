package com.xdj.ainocodeapp.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author: DJ
 * @date: 2025-11-30  21:58
 * @description: 腾讯云COS配置
 */
@Configuration
@ConfigurationProperties(prefix = "qcloud.cos")
@Data
public class COSProperties {
    private String secretId;
    private String secretKey;
    private String region;
    private String url;
    private String bucketName;
}
