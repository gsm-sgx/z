package com.hospital.catering.controller.other;

import com.hospital.catering.pojo.dto.doctor.PatientQueryDTO;
import com.hospital.catering.pojo.vo.doctor.PatientQueryVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 其他人员-患者查询接口
 * 负责其他人员通过手机号+姓名查询患者相关信息
 */
@RestController
@RequestMapping("/other/patient")
public interface OtherPatientController {

    /**
     * 查询患者信息（其他人员）
     * 功能：其他人员通过患者手机号和真实姓名双重验证，查询患者的床位信息和健康限制（过敏/饮食）
     * @param dto 查询参数（含患者手机号、真实姓名）
     * @return 患者查询VO（含床位编码、过敏成分列表、饮食限制列表）
     */
    @PostMapping("/query")
    ResponseVO<PatientQueryVO> queryPatientInfo(@Valid @RequestBody PatientQueryDTO dto);
}