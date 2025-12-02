package com.hospital.catering.controller.doctor;

import com.hospital.catering.pojo.dto.doctor.PatientAccountDTO;
import com.hospital.catering.pojo.dto.doctor.PatientAccountUpdateDTO;
import com.hospital.catering.pojo.dto.doctor.PatientBedBindDTO;
import com.hospital.catering.pojo.dto.doctor.PatientBedUnbindDTO;
import com.hospital.catering.pojo.vo.doctor.PatientBedBindVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 医护人员-患者管理接口
 * 负责住院患者账号创建、信息修改、床位绑定/解绑
 */
@RestController
@RequestMapping("/doctor/patient")
public interface DoctorPatientController {

    /**
     * 新建住院患者账号（医护人员）
     * 功能：医护人员为住院患者创建账号（角色4），同时绑定病床和录入入院时间
     * @param dto 患者账号创建参数（含登录名、密码、姓名、手机号、病床ID、入院时间）
     * @return 操作结果（成功/失败信息，含患者账号ID）
     */
    @PostMapping("/account")
    ResponseVO<Void> createPatientAccount(@Valid @RequestBody PatientAccountDTO dto);

    /**
     * 修改住院患者账号（医护人员）
     * 功能：医护人员修改患者的真实姓名、手机号等基本信息
     * @param dto 患者信息修改参数（含患者ID、待修改字段）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/account")
    ResponseVO<Void> updatePatientAccount(@Valid @RequestBody PatientAccountUpdateDTO dto);

    /**
     * 绑定患者床位（医护人员）
     * 功能：为已有患者账号绑定病床，更新患者入院时间，同时更新病床状态为“已占用”
     * @param dto 床位绑定参数（含患者ID、病床ID、入院时间）
     * @return 床位绑定详情VO（含患者信息、病床信息、入院时间）
     */
    @PostMapping("/bed/bind")
    ResponseVO<PatientBedBindVO> bindPatientBed(@Valid @RequestBody PatientBedBindDTO dto);

    /**
     * 解绑患者床位（医护人员）
     * 功能：患者出院时解绑床位，更新出院时间，同时更新病床状态为“空闲”
     * @param dto 床位解绑参数（含患者ID、出院时间）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/bed/unbind")
    ResponseVO<Void> unbindPatientBed(@Valid @RequestBody PatientBedUnbindDTO dto);
}