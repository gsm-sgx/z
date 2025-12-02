package com.hospital.catering.pojo.vo.common;

import com.hospital.catering.pojo.vo.canteen.MealSetVO;
import com.hospital.catering.pojo.vo.canteen.DishVO;
import lombok.Data;
import java.util.List;

@Data
public class AIRecommendVO {
    private String recommendReason; // 推荐理由（如“符合低糖限制，不含过敏成分”）
    private List<DishVO> dishList; // 推荐菜品列表
    private List<MealSetVO> mealSetList; // 推荐套餐列表
}