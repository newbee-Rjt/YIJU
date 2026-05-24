package com.project.lease.common.config.minio;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author:HI
 * @createTime:2025-07-30
 */
@ConfigurationProperties(prefix = "minio")
@Data
@Component
public class MinioProperties {

    private String endpoint;

    private String accessKey;

    private String secretKey;

    private String bucketName;
}
