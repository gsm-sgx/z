package com.hospital.catering.pojo.vo.canteen;

import com.hospital.catering.pojo.vo.common.IngredientVO;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class DishVO {
    private Long id; // 菜品ID
    private String name; // 菜品名称
    private Long categoryId; // 分类ID
    private String categoryName; // 分类名称
    private BigDecimal price; // 单价
    private String imageUrl; // 图片URL
    private String description; // 描述
    private DishNutritionVO nutritionInfo; // 营养信息
    private String tags; // 辅助标签
    private Integer isAvailable; // 是否上架：1-是，0-否
    private String isAvailableDesc; // 上架状态描述
    private List<IngredientVO> ingredientList; // 成分列表
    private BigDecimal avgRating; // 平均评分
    private Integer ratingCount; // 评分次数
}