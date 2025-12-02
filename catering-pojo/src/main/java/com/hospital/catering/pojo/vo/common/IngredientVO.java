package com.hospital.catering.pojo.vo.common;

import lombok.Data;

@Data
public class IngredientVO {
    private Long id; // 成分ID
    private String name; // 成分名称
    private String category; // 成分类别
    private Integer isCommonAllergen; // 是否常见过敏源：1-是，0-否
    private String isCommonAllergenDesc; // 过敏源描述（1→“是”，0→“否”）
}