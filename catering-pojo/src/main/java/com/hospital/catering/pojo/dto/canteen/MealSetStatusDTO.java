package com.hospital.catering.pojo.dto.canteen;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class MealSetStatusDTO {
    @NotNull(message = "套餐ID不能为空")
    private Long setId; // 套餐ID

    @NotNull(message = "是否上架不能为空")
    private Integer isAvailable; // 是否上架：1-是，0-否（枚举：0,1）
}