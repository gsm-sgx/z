package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("dish_approval")
public class DishApproval {
    @TableId(type = IdType.AUTO)
    private Long id; // 审批记录ID

    @TableField("dish_id")
    private Long dishId; // 菜品ID（外键，关联dish.id）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（外键，关联meal_set.id）

    @TableField("action_type")
    private Integer actionType; // 操作类型：1-新增，2-修改，3-删除

    @TableField(value = "status", defaultValue = "0")
    private Integer status; // 审批状态：0-待审，1-通过，2-驳回

    @TableField("submitter_id")
    private Long submitterId; // 提交人ID（外键，关联sys_user.id）

    @TableField("approver_id")
    private Long approverId; // 审批人ID（外键，关联sys_user.id）

    @TableField("original_data")
    private String originalData; // 原始数据快照（JSON格式）

    @TableField("new_data")
    private String newData; // 待审批新数据（JSON格式）

    @TableField("reason")
    private String reason; // 驳回原因

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 提交时间

    @TableField("approve_time")
    private LocalDateTime approveTime; // 审批完成时间
}