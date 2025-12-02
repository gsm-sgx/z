package com.hospital.catering.pojo.dto.common;

import lombok.Data;
import jakarta.validation.constraints.Max;

@Data
public class AIRecommendQueryDTO {
    @Max(value = 100, message = "查询关键词长度不能超过100字符")
    private String keywords; // 查询关键词（可选）

    private Boolean excludeAllergy = true; // 是否排除过敏成分（默认true）

    private Boolean matchRestriction = true; // 是否匹配饮食限制（默认true）
}