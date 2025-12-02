package com.hospital.catering.pojo.vo.common;

import lombok.Data;

@Data
public class DietaryRestrictionVO {
    private Long id; // 限制ID
    private String name; // 限制名称
    private String description; // 限制描述
}