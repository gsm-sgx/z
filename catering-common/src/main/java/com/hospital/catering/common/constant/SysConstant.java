package com.hospital.catering.common.constant;

/**
 * 系统常量类
 */
public class SysConstant {
    // 角色枚举
    public static final Integer ROLE_DOCTOR = 1; // 医护人员
    public static final Integer ROLE_CANTEEN = 2; // 食堂
    public static final Integer ROLE_DELIVER = 3; // 配送员
    public static final Integer ROLE_ADMIN = 0; // 管理员（系统内置）

    // 账号状态枚举
    public static final Integer STATUS_ENABLE = 1; // 启用
    public static final Integer STATUS_DISABLE = 0; // 禁用

    // 角色描述映射
    public static String getRoleDesc(Integer role) {
        return switch (role) {
            case 1 -> "医护人员";
            case 2 -> "食堂";
            case 3 -> "配送员";
            case 0 -> "管理员";
            default -> "未知角色";
        };
    }

    // 状态描述映射
    public static String getStatusDesc(Integer status) {
        return status == 1 ? "启用" : "禁用";
    }
}