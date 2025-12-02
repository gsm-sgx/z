package com.hospital.catering.pojo.vo.doctor;

import com.hospital.catering.pojo.vo.common.DietaryRestrictionVO;
import com.hospital.catering.pojo.vo.common.IngredientVO;
import lombok.Data;
import java.util.List;

@Data
public class PatientQueryVO {
    private Long userId; // 患者ID
    private String realName; // 患者姓名
    private String phone; // 患者手机号
    private String bedFullCode; // 病床编码（如“A栋-301-02”）
    private List<IngredientVO> allergyList; // 过敏成分列表
    private List<DietaryRestrictionVO> restrictionList; // 饮食限制列表
}