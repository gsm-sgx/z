package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_user")
public class SysUser {
    @TableId(type = IdType.AUTO) // 若为雪花ID，改为IdType.ID_WORKER
    private Long id; // 用户ID（由应用层生成，如雪花ID）

    @TableField(value = "username", unique = true)
    private String username; // 登录名（手机号）（唯一索引）

    @TableField("password")
    private String password; // BCrypt加密密码

    @TableField("real_name")
    private String realName; // 真实姓名

    @TableField("phone")
    private String phone; // 手机号

    @TableField("role")
    private Integer role; // 角色：0-管理员, 1-用户, 2-食堂, 3-配送员

    @TableField(value = "status", defaultValue = "1")
    private Integer status; // 账号状态：1-启用，0-禁用

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 注册时间

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 最后更新时间
}