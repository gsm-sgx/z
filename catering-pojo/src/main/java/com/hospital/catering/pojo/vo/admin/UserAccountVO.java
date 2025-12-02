package com.hospital.catering.pojo.vo.admin;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserAccountVO {
    private Long id; // 用户ID
    private String username; // 登录名（手机号）
    private String realName; // 真实姓名
    private String phone; // 手机号
    private Integer role; // 角色：1-医护人员，2-食堂，3-配送员
    private String roleDesc; // 角色描述
    private Integer status; // 账号状态：1-启用，0-禁用
    private String statusDesc; // 状态描述
    private LocalDateTime createTime; // 注册时间
}