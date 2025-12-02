package com.hospital.catering.pojo.vo.doctor;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PatientBedBindVO {
    private Long id; // 绑定记录ID
    private Long userId; // 患者ID
    private String patientName; // 患者姓名
    private Long bedId; // 病床ID
    private String bedFullCode; // 病床唯一编码（如“A栋-301-02”）
    private LocalDateTime admissionTime; // 入院时间
    private Integer status; // 状态：1-住院中，2-已出院
    private String statusDesc; // 状态描述
}