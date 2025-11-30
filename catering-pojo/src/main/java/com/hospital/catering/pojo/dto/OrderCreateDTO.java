package com.hospital.catering.pojo.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import java.util.List;

@Data
public class OrderCreateDTO {
    @NotNull(message = "收货地址ID不能为空")
    private Long addressId; // 收货地址ID

    @NotNull(message = "订单类型不能为空")
    private Integer orderType; // 订单类型：0-堂食，1-病房配送，2-到店取餐（枚举：0,1,2）

    @Max(value = 200, message = "用户备注长度不能超过200字符")
    private String userRemark; // 用户备注（可选）

    @NotNull(message = "购物车ID列表不能为空")
    private List<Long> cartIds; // 购物车ID列表
}