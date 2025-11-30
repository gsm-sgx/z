package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("hospital_bed")
public class HospitalBed {
    @TableId(type = IdType.AUTO)
    private Long id; // 病床ID

    @TableField("building")
    private String building; // 楼栋

    @TableField("ward_no")
    private String wardNo; // 病房号

    @TableField("bed_no")
    private String bedNo; // 床位号

    @TableField(value = "full_code", unique = true)
    private String fullCode; // 唯一编码，如"A栋-301-02"

    @TableField(value = "status", defaultValue = "0")
    private Integer status; // 0-空闲，1-占用，2-维修

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
}