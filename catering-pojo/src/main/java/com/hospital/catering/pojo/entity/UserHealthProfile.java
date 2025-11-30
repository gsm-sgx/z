package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_health_profile")
public class UserHealthProfile {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID（补充自增主键，原表无主键）

    @TableField("user_id")
    private Long userId; // 关联用户ID（外键，关联sys_user.id，级联删除）

    @TableField("diseases")
    private String diseases; // 疾病列表（JSON格式）

    @TableField("notes")
    private String notes; // 其他备注

    @TableField("update_time")
    private LocalDateTime updateTime; // 更新时间
}