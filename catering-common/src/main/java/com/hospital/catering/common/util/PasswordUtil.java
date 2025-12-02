package com.hospital.catering.common.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 密码加密工具类（BCrypt算法）
 */
@Component
public class PasswordUtil {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 密码加密（不可逆）
     * @param rawPassword 原始密码（明文）
     * @return 加密后的密码（存入数据库）
     */
    public static String encrypt(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * 密码校验（明文 vs 加密后密码）
     * @param rawPassword 原始密码（登录时输入的明文）
     * @param encodedPassword 加密后的密码（数据库存储的）
     * @return 是否匹配
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}