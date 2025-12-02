package com.hospital.catering.controller.common;

import com.hospital.catering.pojo.dto.common.AIRecommendQueryDTO;
import com.hospital.catering.pojo.vo.common.AIRecommendVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 通用-AI推荐接口
 * 所有角色均可获取AI推荐的菜品/套餐（结合用户健康限制）
 */
@RestController
@RequestMapping("/common/ai")
public interface CommonAIRecommendController {

    /**
     * AI菜品推荐（通用）
     * 功能：根据当前登录用户的健康限制（过敏/饮食）和可选关键词，AI推荐合适的菜品/套餐
     * @param dto 推荐查询参数（含关键词、是否排除过敏、是否匹配饮食限制，均为可选）
     * @return AI推荐结果VO（含推荐理由、推荐菜品列表、推荐套餐列表）
     */
    @PostMapping("/recommend")
    ResponseVO<AIRecommendVO> getAIRecommend(@Valid @RequestBody(required = false) AIRecommendQueryDTO dto);
}