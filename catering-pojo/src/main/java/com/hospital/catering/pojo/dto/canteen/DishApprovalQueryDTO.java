package com.hospital.catering.pojo.dto.canteen;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class DishApprovalQueryDTO {
    @NotNull(message = "菜品/套餐ID不能为空")
    private Long id; // 菜品/套餐ID

    @NotNull(message = "类型不能为空")
    private Integer type; // 类型：1-菜品，2-套餐（枚举：1,2）

    @NotNull(message = "审批状态不能为空")
    private Integer status; // 审批状态：0-待审，1-通过，2-驳回（枚举：0,1,2）
}