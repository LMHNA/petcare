package com.petcare.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtils {
    /**
     * 生成jwt
     * 使用Hs256算法，私钥使用固定密钥
     *
     * @param secretKey jwt密钥
     * @param ttlMills  jwt过期时间（毫秒）
     * @param claims    设置的信息
     * @return
     */

    public static String createJwt(String secretKey, long ttlMills, Map<String, Object> claims) {
        // HS256 要求密钥长度 >= 256 bits（32 字节），hmacShaKeyFor 会做这个校验
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        // 生成jwt的过期时间
        Date exp = new Date(System.currentTimeMillis() + ttlMills);

        //设置jwt的body
        return Jwts.builder()
                .setClaims(claims)
                .signWith(key, Jwts.SIG.HS256)
                .setExpiration(exp)
                .compact();
    }

    /**
     * Token解密
     *
     * @param secretKey jwt秘钥 此秘钥一定要保留好在服务端, 不能暴露出去, 否则sign就可以被伪造, 如果对接多个客户端建议改造成多个
     * @param token     加密后的token
     * @return
     */
    public static Claims parseJwt(String secretKey, String token) {
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}