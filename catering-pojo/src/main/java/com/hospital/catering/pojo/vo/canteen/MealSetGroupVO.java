package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;
import java.util.List;

@Data
public class MealSetGroupVO {
    private Long id; // 可选组ID
    private String groupName; // 组名称（如“主食”“配菜”）
    private Integer minChoose; // 最少选择数量
    private Integer maxChoose; // 最多选择数量
    private String description; // 组描述
    private List<MealSetGroupItemVO> itemList; // 组内菜品列表
}