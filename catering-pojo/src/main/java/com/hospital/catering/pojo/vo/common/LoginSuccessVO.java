package com.hospital.catering.pojo.vo.common;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 登录成功响应VO
 */
@Data
public class LoginSuccessVO {

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 角色（0-管理员, 1-用户, 2-食堂, 3-配送员）
     */
    private Integer role;

    /**
     * 登录令牌（有效期30分钟）
     */
    private String token;

    /**
     * Token过期时间（前端可用于倒计时）
     */
    private LocalDateTime expireTime;
}