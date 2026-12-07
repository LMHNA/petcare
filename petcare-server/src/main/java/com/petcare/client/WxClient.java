package com.petcare.client;

import com.petcare.errorcode.ErrorCode;
import com.petcare.exception.BizException;
import com.petcare.properties.UserProperties;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;

@Component
public class WxClient {

    @Resource
    private RestTemplate restTemplate;
    @Resource
    private UserProperties userProperties;

    public WxSessionVO code2Session(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session"
                + "?appid={appid}&secret={secret}&js_code={code}"
                + "&grant_type=authorization_code";

        HashMap<String, String> params = new HashMap<>();
        params.put("appid", userProperties.getAppid());
        params.put("secret", userProperties.getSecret());
        params.put("code", code);

        WxSessionVO res = restTemplate.getForObject(url, WxSessionVO.class, params);

        if (res == null || res.getErrcode() != null && res.getErrcode() != 0) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        return res;
    }
}

