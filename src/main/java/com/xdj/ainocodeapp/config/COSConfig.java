package com.xdj.ainocodeapp.config;

import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;
import com.qcloud.cos.http.HttpProtocol;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.qcloud.cos.region.Region;

/**
 * @author: DJ
 * @date: 2025-11-30  21:58
 * @description: 腾讯云COS配置
 */
@Configuration
public class COSConfig {
    private final COSProperties COSProperties;

    public COSConfig(COSProperties COSProperties) {
        this.COSProperties = COSProperties;
    }

    @Bean
    public COSClient cosClient() {
        COSCredentials cred = new BasicCOSCredentials(COSProperties.getSecretId(), COSProperties.getSecretKey());
        Region region = new Region(COSProperties.getRegion());
        ClientConfig clientConfig = new ClientConfig(region);
        clientConfig.setHttpProtocol(HttpProtocol.https);
        return new COSClient(cred, clientConfig);
    }
}
