package com.hospital.catering.pojo.vo.common;

import lombok.Data;

@Data
public class UserAddressVO {
    private Long id; // 地址ID
    private String recipientName; // 收货人姓名
    private String phone; // 联系电话
    private String building; // 楼栋
    private String floor; // 楼层
    private String roomNo; // 房间号/病房号
    private String fullAddress; // 完整地址（拼接后：楼栋+楼层+房间号）
    private Integer isDefault; // 是否默认地址：1-是，0-否
    private String isDefaultDesc; // 默认地址描述
}