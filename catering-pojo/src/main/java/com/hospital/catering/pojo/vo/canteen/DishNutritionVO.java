package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class DishNutritionVO {
    private Long id; // 营养ID
    private Integer calories; // 热量（千卡）
    private BigDecimal sugarG; // 糖分（克）
    private BigDecimal saltG; // 盐分（克）
    private BigDecimal proteinG; // 蛋白质（克）
    private BigDecimal fatG; // 脂肪（克）
}