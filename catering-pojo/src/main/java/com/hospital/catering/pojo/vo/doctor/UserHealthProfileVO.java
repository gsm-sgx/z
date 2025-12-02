package com.hospital.catering.pojo.vo.doctor;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserHealthProfileVO {
    private List<String> diseases; // 疾病列表
    private String notes; // 其他备注
    private LocalDateTime updateTime; // 更新时间
}