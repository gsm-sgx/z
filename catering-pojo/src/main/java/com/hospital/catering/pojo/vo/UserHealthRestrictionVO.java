package com.hospital.catering.pojo.vo;

import lombok.Data;
import java.util.List;

@Data
public class UserHealthRestrictionVO {
    private Long userId; // 用户ID
    private List<IngredientVO> allergyList; // 过敏成分列表
    private List<DietaryRestrictionVO> restrictionList; // 饮食限制列表
}