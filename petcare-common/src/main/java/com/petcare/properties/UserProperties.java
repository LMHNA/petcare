package com.petcare.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties("petcare.wx")
public class UserProperties {
    private String appid;
    private String secret;
    private String mockOpenid;
}
