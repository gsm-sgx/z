package com.hospital.catering.common.util;

import java.util.UUID;

/**
 * Token生成与解析工具类
 */
public class TokenUtils {

    /**
     * 生成UUID格式的Token（32位无横线）
     */
    public static String generateToken() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    /**
     * 生成带用户标识的Token（便于调试，格式：用户ID-Token）
     */
    public static String generateTokenWithUserId(Long userId) {
        return userId + "-" + generateToken();
    }

    /**
     * 从Token中解析用户ID（配合generateTokenWithUserId使用）
     * @param token 登录时生成的Token
     * @return 用户ID（解析失败返回null）
     */
    public static Long parseUserIdFromToken(String token) {
        try {
            if (token == null || !token.contains("-")) {
                return null;
            }
            String userIdStr = token.split("-")[0];
            return Long.parseLong(userIdStr);
        } catch (Exception e) {
            return null;
        }
    }
}