package com.petcare.controller;

import com.petcare.constant.JwtClaimConstant;
import com.petcare.dto.LoginDTO;
import com.petcare.entity.TAdmin;
import com.petcare.properties.JwtProperties;
import com.petcare.result.Result;
import com.petcare.service.ITAdminService;
import com.petcare.utils.JwtUtils;
import com.petcare.vo.LoginVO;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;

@RestController
@RequestMapping("/api/admin/auth")
public class AdminAuthController {

    @Resource
    private ITAdminService itAdminService;
    @Resource
    private JwtProperties jwtProperties;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        //查询相关用户
        TAdmin admin = itAdminService.login(dto);
        //登录成功后，生成jwt令牌
        HashMap<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimConstant.ADMIN_ID, admin.getId());
        String token = JwtUtils.createJwt(jwtProperties.getAdminSecretKey(), jwtProperties.getAdminTtl(),
                claims);

        LoginVO loginVO = LoginVO.builder()
                .token(token)
                .admin(LoginVO.AdminVO.builder()
                        .nickname(admin.getNickname())
                        .build())
                .build();

        return Result.ok(loginVO);
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader("Authorization") String header) {
        String token = header.substring(7);
        Claims claims = JwtUtils.parseJwt(jwtProperties.getAdminSecretKey(), token);
        long remainMs = claims.getExpiration().getTime() - System.currentTimeMillis();
        if (remainMs > 0) {
            stringRedisTemplate.opsForValue()
                    .set("jwt:blacklist:" + DigestUtils.md5DigestAsHex(token.getBytes(StandardCharsets.UTF_8))//不存明文token
                            , "1"
                            , Duration.ofMillis(remainMs));//ttl = 剩余有效期
        }
        return Result.ok();
    }
}
