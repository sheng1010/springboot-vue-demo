package com.example.demo.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtil {

    // 密钥
    private static final String KEY = "itheima";

    /**
     * 生成 token
     * @param claims 业务数据
     * @return token 字符串
     */
    public static String genToken(Map<String, Object> claims) {
        return JWT.create()
                .withClaim("claims", claims)   // 存放业务数据
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 12)) // 12小时过期
                .sign(Algorithm.HMAC256(KEY));  // 使用 HMAC256 签名
    }

    /**
     * 解析 token
     * @param token token字符串
     * @return 解析出的业务数据
     */
    public static Map<String, Object> parseToken(String token) {
        return JWT.require(Algorithm.HMAC256(KEY))
                .build()
                .verify(token)
                .getClaim("claims")
                .asMap();
    }
}
