package com.hospital.catering.pojo.vo.doctor;

import lombok.Data;

@Data
public class HospitalBedVO {
    private Long id; // 病床ID
    private String building; // 楼栋
    private String wardNo; // 病房号
    private String bedNo; // 床位号
    private String fullCode; // 唯一编码
    private Integer status; // 状态：0-空闲，1-已占用，2-维修中
    private String statusDesc; // 状态描述（0→“空闲”，1→“已占用”，2→“维修中”）
    private String patientName; // 占用患者姓名（状态为1时返回）
    private String patientPhone; // 占用患者手机号（状态为1时返回）
}