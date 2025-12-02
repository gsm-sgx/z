package com.hospital.catering.pojo.dto.canteen;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;

@Data
public class AfterSaleApprovalDTO {
    @NotNull(message = "退餐申请ID不能为空")
    private Long afterSaleId; // 退餐申请ID

    @NotNull(message = "审批结果不能为空")
    private Integer status; // 审批结果：1-同意，2-拒绝（枚举：1,2）

    @Max(value = 200, message = "驳回原因长度不能超过200字符")
    @NotBlank(message = "驳回原因不能为空", groups = RejectGroup.class)
    private String rejectReason; // 驳回原因（拒绝时必填）

    // 分组校验：拒绝时触发必填校验
    public interface RejectGroup {}
}