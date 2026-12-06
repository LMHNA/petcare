package com.petcare.interceptor;

import com.petcare.constant.JwtClaimConstant;
import com.petcare.errorcode.ErrorCode;
import com.petcare.exception.BizException;
import com.petcare.properties.JwtProperties;
import com.petcare.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    @Resource
    private JwtProperties jwtProperties;
    @Resource
    private StringRedisTemplate stringredisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        String token = header.substring(7);

        try {
            Claims claims = JwtUtils.parseJwt(
                    jwtProperties.getAdminSecretKey(), token);// 去掉 "Bearer "

            String key = "jwt:blacklist:" + DigestUtils.md5DigestAsHex(token.getBytes(StandardCharsets.UTF_8));
            if (stringredisTemplate.hasKey(key)) {
                throw new BizException(ErrorCode.UNAUTHORIZED);
            }

            Object v = claims.get(JwtClaimConstant.ADMIN_ID);
            request.setAttribute(JwtClaimConstant.ADMIN_ID, ((Number) v).longValue());
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            log.warn("token 校验失败: {}", e.getMessage());
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
    }
}
