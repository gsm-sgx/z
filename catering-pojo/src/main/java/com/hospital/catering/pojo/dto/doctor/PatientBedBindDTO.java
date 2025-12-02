package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
public class PatientBedBindDTO {
    @NotNull(message = "住院患者ID不能为空")
    private Long userId; // 住院患者ID（role=4）

    @NotNull(message = "病床ID不能为空")
    private Long bedId; // 病床ID

    @NotNull(message = "入院时间不能为空")
    private LocalDateTime admissionTime; // 入院时间
}