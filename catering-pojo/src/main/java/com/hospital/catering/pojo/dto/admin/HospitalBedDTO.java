package com.hospital.catering.pojo.dto.admin;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;

@Data
public class HospitalBedDTO {
    private Long id; // 病床ID（新增时无需传）

    @NotBlank(message = "楼栋不能为空")
    @Max(value = 20, message = "楼栋长度不能超过20字符")
    private String building; // 楼栋（如“A栋”）

    @NotBlank(message = "病房号不能为空")
    @Max(value = 20, message = "病房号长度不能超过20字符")
    private String wardNo; // 病房号（如“301”）

    @NotBlank(message = "床位号不能为空")
    @Max(value = 10, message = "床位号长度不能超过10字符")
    private String bedNo; // 床位号（如“02”）

    @NotBlank(message = "唯一编码不能为空")
    @Max(value = 50, message = "唯一编码长度不能超过50字符")
    private String fullCode; // 唯一编码（如“A栋-301-02”）

    @NotNull(message = "病床状态不能为空")
    private Integer status; // 状态：0-空闲，1-已占用，2-维修中（枚举：0,1,2）
}