package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Data
public class UserHealthRestrictionDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId; // 用户ID

    private List<Long> allergyIds; // 过敏成分ID列表（可选）

    private List<Long> restrictionIds; // 饮食限制ID列表（可选）
}