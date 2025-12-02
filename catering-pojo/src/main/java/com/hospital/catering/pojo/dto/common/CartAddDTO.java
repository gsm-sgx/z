package com.hospital.catering.pojo.dto.common;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.AssertTrue;

@Data
public class CartAddDTO {
    private Long dishId; // 菜品ID（与套餐ID互斥）

    private Long setmealId; // 套餐ID（与菜品ID互斥）

    @NotNull(message = "数量不能为空")
    @Min(value = 1, message = "数量不能小于1")
    private Integer quantity; // 数量

    // 校验：dishId和setmealId必须互斥（不能同时为空或同时不为空）
    @AssertTrue(message = "菜品ID和套餐ID必须二选一")
    public boolean isIdValid() {
        return (dishId != null && setmealId == null) || (dishId == null && setmealId != null);
    }
}