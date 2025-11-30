package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_address")
public class UserAddress {
    @TableId(type = IdType.AUTO)
    private Long id; // 地址ID

    @TableField("user_id")
    private Long userId; // 用户ID（外键，关联sys_user.id）

    @TableField("recipient_name")
    private String recipientName; // 收货人姓名

    @TableField("phone")
    private String phone; // 联系电话

    @TableField("building")
    private String building; // 楼栋（如"A栋"）

    @TableField("floor")
    private String floor; // 楼层（如"4层"）

    @TableField("room_no")
    private String roomNo; // 房间号/病房号（如"403"）

    @TableField(value = "is_default", defaultValue = "0")
    private Integer isDefault; // 是否默认地址：1-是，0-否

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间

    @TableField(value = "is_hospital_valid", defaultValue = "0")
    private Integer isHospitalValid; // 是否为医院审核通过的有效配送地址：0-否，1-是
}