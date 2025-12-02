package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.dto.admin.HospitalBedDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.doctor.HospitalBedVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 管理员-病床管理接口
 * 负责医院病床的新增、修改、查询、删除及分页列表查询
 */
@RestController
@RequestMapping("/admin/hospital-bed")
public interface AdminHospitalBedController {

    /**
     * 新增病床（管理员）
     * 功能：管理员新增病床信息，需设置楼栋、病房号、床位号、唯一编码及初始状态
     * @param dto 病床新增参数（含楼栋、病房号、床位号、唯一编码、状态）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping
    ResponseVO<Void> addHospitalBed(@Valid @RequestBody HospitalBedDTO dto);

    /**
     * 修改病床（管理员）
     * 功能：管理员修改病床的位置信息（楼栋、病房号等）或状态（空闲/占用/维修中）
     * @param dto 病床修改参数（含病床ID、待修改字段）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping
    ResponseVO<Void> updateHospitalBed(@Valid @RequestBody HospitalBedDTO dto);

    /**
     * 查询病床详情（管理员）
     * 功能：根据病床ID查询完整信息，含位置信息、状态及占用患者信息（若已占用）
     * @param id 病床ID
     * @return 病床详情VO
     */
    @GetMapping("/{id}")
    ResponseVO<HospitalBedVO> getHospitalBedDetail(@PathVariable Long id);

    /**
     * 删除病床（管理员）
     * 功能：管理员删除未占用的病床，若病床处于占用或维修状态则删除失败
     * @param id 病床ID
     * @return 操作结果（成功/失败信息）
     */
    @DeleteMapping("/{id}")
    ResponseVO<Void> deleteHospitalBed(@PathVariable Long id);

    /**
     * 分页查询病床列表（管理员）
     * 功能：支持按楼栋、病房号、状态筛选，返回分页结果及病床占用情况
     * @param building 楼栋（可选）
     * @param wardNo 病房号（可选）
     * @param status 病床状态（0-空闲，1-已占用，2-维修中，可选）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页病床列表VO（含总条数、总页数、当前页数据）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<HospitalBedVO>> getHospitalBedPage(
            @RequestParam(required = false) String building,
            @RequestParam(required = false) String wardNo,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}