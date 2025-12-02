package com.hospital.catering.pojo.vo.common;

import com.hospital.catering.pojo.vo.doctor.UserHealthProfileVO;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserProfileVO {
    private Long id; // 用户ID
    private String username; // 登录名（手机号）
    private String realName; // 真实姓名
    private String phone; // 手机号
    private Integer role; // 角色：0-管理员,1-医护人员,2-食堂,3-配送员,4-患者,5-其他人员
    private String roleDesc; // 角色描述
    private Integer status; // 账号状态：1-启用，0-禁用
    private String statusDesc; // 状态描述
    private LocalDateTime createTime; // 注册时间
    // 患者专属字段
    private String bedFullCode; // 病床编码（患者角色返回）
    private LocalDateTime admissionTime; // 入院时间（患者角色返回）
    // 健康限制字段
    private List<IngredientVO> allergyList; // 过敏成分列表
    private List<DietaryRestrictionVO> restrictionList; // 饮食限制列表
    private UserHealthProfileVO healthProfile; // 健康档案（疾病列表等）
}