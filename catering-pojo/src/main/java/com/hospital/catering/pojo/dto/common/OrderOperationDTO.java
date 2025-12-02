package com.hospital.catering.pojo.dto.common;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;

@Data
public class OrderOperationDTO {
    @NotBlank(message = "订单编号不能为空")
    @Max(value = 32, message = "订单编号长度不能超过32字符")
    private String orderNo; // 订单编号
}