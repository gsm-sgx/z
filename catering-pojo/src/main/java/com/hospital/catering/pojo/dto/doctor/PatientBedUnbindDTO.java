package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
public class PatientBedUnbindDTO {
    @NotNull(message = "患者ID不能为空")
    private Long userId; // 患者ID

    @NotNull(message = "出院时间不能为空")
    private LocalDateTime dischargeTime; // 出院时间
}