package com.hospital.catering.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hospital.catering.common.constant.SysConstant;
import com.hospital.catering.common.util.PasswordUtil;
import com.hospital.catering.mapper.SysUserMapper;
import com.hospital.catering.pojo.dto.admin.UserAccountDTO;
import com.hospital.catering.pojo.dto.admin.UserStatusDTO;
import com.hospital.catering.pojo.entity.SysUser;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.admin.UserAccountVO;
import com.hospital.catering.service.SysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 系统用户服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Resource
    private SysUserMapper sysUserMapper;

    /**
     * 创建账号：参数校验→账号去重→密码加密→保存数据库
     */
    @Override
    @Transactional(rollbackFor = Exception.class) // 事务：异常回滚
    public void createUserAccount(UserAccountDTO dto) {
        // 1. 校验角色是否合法（只能创建1-医护、2-食堂、3-配送员）
        if (!List.of(SysConstant.ROLE_DOCTOR, SysConstant.ROLE_CANTEEN, SysConstant.ROLE_DELIVER).contains(dto.getRole())) {
            throw new IllegalArgumentException("角色类型不合法（仅支持1-医护人员、2-食堂、3-配送员）");
        }

        // 2. 校验账号是否已存在（用户名=手机号，唯一）
        SysUser existingUser = sysUserMapper.selectByUsername(dto.getUsername());
        if (existingUser != null) {
            throw new IllegalArgumentException("该手机号已注册账号，请勿重复创建");
        }

        // 3. 密码加密（BCrypt不可逆加密）
        String encryptedPassword = PasswordUtil.encrypt(dto.getPassword());

        // 4. DTO 转换为 Entity，设置默认值
        SysUser sysUser = new SysUser();
        BeanUtils.copyProperties(dto, sysUser);
        sysUser.setPassword(encryptedPassword); // 存入加密后的密码
        sysUser.setStatus(SysConstant.STATUS_ENABLE); // 新建账号默认启用

        // 5. 保存到数据库
        sysUserMapper.insert(sysUser);
    }

    /**
     * 修改账号状态：校验用户存在→校验状态合法→更新数据库
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUserStatus(UserStatusDTO dto) {
        // 1. 校验用户是否存在
        SysUser sysUser = sysUserMapper.selectById(dto.getUserId());
        if (sysUser == null) {
            throw new IllegalArgumentException("用户ID不存在，无法修改状态");
        }

        // 2. 校验状态是否合法（只能是0-禁用、1-启用）
        if (!List.of(SysConstant.STATUS_ENABLE, SysConstant.STATUS_DISABLE).contains(dto.getStatus())) {
            throw new IllegalArgumentException("账号状态不合法（仅支持0-禁用、1-启用）");
        }

        // 3. 若状态无变化，直接返回
        if (sysUser.getStatus().equals(dto.getStatus())) {
            return;
        }

        // 4. 更新状态
        SysUser updateUser = new SysUser();
        updateUser.setId(dto.getUserId());
        updateUser.setStatus(dto.getStatus());
        sysUserMapper.updateById(updateUser);
    }

    /**
     * 分页查询：数据库查询→Entity转VO→封装分页结果
     */
    @Override
    public PageVO<UserAccountVO> getUserAccountPage(String phone, String realName, Integer role, Integer pageNum, Integer pageSize) {
        // 1. 构建分页对象
        Page<SysUser> page = new Page<>(pageNum, pageSize);

        // 2. 数据库查询（多条件筛选）
        IPage<SysUser> userIPage = sysUserMapper.selectUserPage(page, phone, realName, role);

        // 3. Entity 转换为 VO（添加角色描述、状态描述）
        List<UserAccountVO> voList = userIPage.getRecords().stream()
                .map(entity -> {
                    UserAccountVO vo = new UserAccountVO();
                    BeanUtils.copyProperties(entity, vo);
                    vo.setRoleDesc(SysConstant.getRoleDesc(entity.getRole())); // 角色描述
                    vo.setStatusDesc(SysConstant.getStatusDesc(entity.getStatus())); // 状态描述
                    return vo;
                })
                .collect(Collectors.toList());

        // 4. 封装分页VO
        return new PageVO<>(
                userIPage.getTotal(), // 总记录数
                pageNum, // 当前页码
                pageSize, // 每页条数
                voList // 当前页数据
        );
    }
}