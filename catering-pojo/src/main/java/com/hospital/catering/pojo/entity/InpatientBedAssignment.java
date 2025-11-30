package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("inpatient_bed_assignment")
public class InpatientBedAssignment {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID

    @TableField("user_id")
    private Long userId; // 住院患者ID（role=4）

    @TableField("bed_id")
    private Long bedId; // 病床ID

    @TableField("assigned_by")
    private Long assignedBy; // 绑定操作人（医护人员，role=1）

    @TableField("admission_time")
    private LocalDateTime admissionTime; // 入院时间

    @TableField("discharge_time")
    private LocalDateTime dischargeTime; // 出院时间（NULL=未出院）

    @TableField(value = "status", defaultValue = "1")
    private Integer status; // 1-住院中，2-已出院

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
}