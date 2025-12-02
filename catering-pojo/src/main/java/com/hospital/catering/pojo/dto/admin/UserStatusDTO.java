package com.hospital.catering.pojo.dto.admin;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class UserStatusDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId; // 用户ID

    @NotNull(message = "账号状态不能为空")
    private Integer status; // 账号状态：1-启用，0-禁用（枚举：0,1）
}