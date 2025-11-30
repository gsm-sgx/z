package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("patient_guardian")
public class PatientGuardian {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID

    @TableField("patient_user_id")
    private Long patientUserId; // 住院患者ID (role=4)

    @TableField("guardian_user_id")
    private Long guardianUserId; // 监护人/家属ID (role=5)

    @TableField(value = "relation_type", defaultValue = "0")
    private Integer relationType; // 关系类型: 1-配偶, 2-子女, 3-父母, 4-兄弟姐妹, 5-其他

    @TableField(value = "verified", defaultValue = "0")
    private Integer verified; // 是否已验证: 0-未验证, 1-已验证（如短信确认）

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
}