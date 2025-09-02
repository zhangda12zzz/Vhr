package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.RoleMapper;
import org.javaboy.vhr.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 角色管理服务类
 * <p>
 * 提供角色相关的业务逻辑，包括获取所有角色、添加新角色和删除角色。
 * </p>
 */
@Service
public class RoleService {

    @Autowired
    RoleMapper roleMapper; // 角色数据访问对象

    /**
     * 获取系统中所有角色
     * <p>
     * 返回所有的角色信息，通常用于角色管理页面显示所有角色列表。
     * </p>
     *
     * @return 所有角色列表
     */
    public List<Role> getAllRoles() {
        return roleMapper.getAllRoles(); // 调用数据层获取角色列表
    }

    /**
     * 添加新角色
     * <p>
     * 在添加角色时，自动为角色名称添加 "ROLE_" 前缀，确保符合 Spring Security 的角色命名规范。
     * </p>
     *
     * @param role 角色对象，包含角色信息
     * @return 插入操作的返回结果，通常是插入成功后的行数
     */
    public Integer addRole(Role role) {
        // 判断角色名称是否已经以 "ROLE_" 开头，如果没有则添加前缀
        if (!role.getName().startsWith("ROLE_")) {
            role.setName("ROLE_" + role.getName());
        }
        return roleMapper.insert(role); // 调用数据层插入新角色
    }

    /**
     * 根据角色 ID 删除角色
     * <p>
     * 该方法用于角色的删除操作，根据角色 ID 删除指定角色。
     * </p>
     *
     * @param rid 角色 ID
     * @return 删除操作的返回结果，通常是删除成功后的行数
     */
    public Integer deleteRoleById(Integer rid) {
        return roleMapper.deleteByPrimaryKey(rid); // 调用数据层删除角色
    }
}
