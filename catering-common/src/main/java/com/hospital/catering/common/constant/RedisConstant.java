package com.hospital.catering.common.constant;

/**
 * Redis常量类（存储键前缀）
 */
public class RedisConstant {

    /**
     * 用户登录Token前缀（格式：LOGIN_TOKEN:用户ID-Token）
     */
    public static final String LOGIN_TOKEN_PREFIX = "LOGIN_TOKEN:";

    /**
     * Token过期时间（30分钟）
     */
    public static final int TOKEN_EXPIRE_MINUTES = 30;
}