package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MealSetVO {
    private Long id; // 套餐ID
    private String name; // 套餐名称
    private Long categoryId; // 分类ID
    private String categoryName; // 分类名称
    private BigDecimal price; // 套餐总价
    private String description; // 套餐描述
    private String tags; // 健康标签
    private Integer isAvailable; // 是否上架：1-是，0-否
    private String isAvailableDesc; // 上架状态描述
    private List<MealSetGroupVO> groupList; // 可选组列表（如“主食2选1”）
    private List<MealSetItemVO> fixedItemList; // 固定菜品列表
    private BigDecimal avgRating; // 平均评分
    private Integer ratingCount; // 评分次数
}