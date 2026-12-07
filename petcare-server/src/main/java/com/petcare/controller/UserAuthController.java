package com.petcare.controller;

import com.petcare.client.WxClient;
import com.petcare.client.WxSessionVO;
import com.petcare.constant.JwtClaimConstant;
import com.petcare.dto.AppLoginDTO;
import com.petcare.entity.TUser;
import com.petcare.properties.JwtProperties;
import com.petcare.properties.UserProperties;
import com.petcare.result.Result;
import com.petcare.service.ITUserService;
import com.petcare.utils.JwtUtils;
import com.petcare.vo.AppLoginVO;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.HashMap;

@RestController
@RequestMapping("/api/app/auth")
public class UserAuthController {
    @Resource
    private UserProperties userProperties;
    @Resource
    private WxClient wxClient;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private ITUserService userService;
    @Resource
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    public Result<AppLoginVO> login(@Valid @RequestBody AppLoginDTO dto) {
        String sessionKey;
        String openid;
        if (StringUtils.hasText(userProperties.getMockOpenid())) {
            sessionKey = "mock-session-key";
            openid = userProperties.getMockOpenid();
        } else {
            WxSessionVO client = wxClient.code2Session(dto.getCode());
            openid = client.getOpenid();
            sessionKey = client.getSession_key();
        }
        TUser user = userService.findOrCreate(openid);
        stringRedisTemplate.opsForValue().set("wx:session:" + openid, sessionKey, Duration.ofDays(7));

        HashMap<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimConstant.USER_ID, user.getId());
        String token = JwtUtils.createJwt(jwtProperties.getUserSecretKey(), jwtProperties.getUserTtl(), claims);

        AppLoginVO vo = AppLoginVO.builder().token(token).user(AppLoginVO.UserVO.builder().nickname(user.getNickname()).build())
                .build();
        return Result.ok(vo);
    }
}
