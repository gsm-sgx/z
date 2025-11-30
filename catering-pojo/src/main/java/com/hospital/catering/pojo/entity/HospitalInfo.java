package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@TableName("hospital_info")
public class HospitalInfo {
    @TableId(type = IdType.INPUT)
    private Long id; // 固定ID=1

    @TableField("name")
    private String name; // 医院名称

    @TableField("latitude")
    private BigDecimal latitude; // 医院中心纬度（如39.904989）

    @TableField("longitude")
    private BigDecimal longitude; // 医院中心经度（如116.405285）

    @TableField("address_text")
    private String addressText; // 医院文字地址（如北京市东城区XX路1号）

    @TableField(value = "delivery_radius_meters", defaultValue = "2000")
    private Integer deliveryRadiusMeters; // 配送服务半径（米），默认2000=2km
}