package com.hospital.catering.pojo.vo.admin;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DishApprovalVO {
    private Long id; // 审批记录ID
    private Long targetId; // 菜品/套餐ID（dishId或setmealId）
    private String targetName; // 菜品/套餐名称
    private Integer type; // 类型：1-菜品，2-套餐
    private String typeDesc; // 类型描述
    private Integer actionType; // 操作类型：1-新增，2-修改，3-删除
    private String actionTypeDesc; // 操作类型描述
    private Integer status; // 审批状态：0-待审，1-通过，2-驳回
    private String statusDesc; // 审批状态描述
    private String submitterName; // 提交人姓名
    private String approverName; // 审批人姓名（已审批时返回）
    private LocalDateTime createTime; // 提交时间
    private LocalDateTime approveTime; // 审批时间（已审批时返回）
    private String reason; // 驳回原因（驳回时返回）
}