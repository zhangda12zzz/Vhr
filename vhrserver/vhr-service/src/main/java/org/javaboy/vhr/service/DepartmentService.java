package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.DepartmentMapper;
import org.javaboy.vhr.model.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 部门服务类，主要用于处理与部门相关的业务逻辑
 *
 * 通过与 `DepartmentMapper` 交互，执行 CRUD 操作，并返回部门信息。
 */
@Service    // 服务类注解，标识该类是一个服务类，Spring 会自动将其注册为 Bean
public class DepartmentService {
    @Autowired
    DepartmentMapper departmentMapper;  // 自动注入 DepartmentMapper 用于与数据库交互

    /**
     * 获取所有部门，以树形结构返回
     * 根部门的 ParentId 一般是 -1，通过递归方式生成树状结构
     *
     * @return List<Department> 所有部门的树形结构列表
     */
    public List<Department> getAllDepartments() {
        // 从数据库获取所有顶级部门（ParentId 为 -1），然后递归查询其子部门
        return departmentMapper.getAllDepartmentsByParentId(-1);
    }

    /**
     * 添加新的部门
     * 在添加部门时，默认启用该部门（enabled = true）
     *
     * @param dep 要添加的部门对象
     */
    public void addDep(Department dep) {
        dep.setEnabled(true);  // 设置部门为启用状态
        departmentMapper.addDep(dep);  // 调用 mapper 添加部门到数据库
    }

    /**
     * 删除指定部门
     *
     * @param dep 要删除的部门对象
     */
    public void deleteDepById(Department dep) {
        departmentMapper.deleteDepById(dep);  // 调用 mapper 删除部门
    }

    /**
     * 获取所有部门（不包含子部门）
     * 该方法用于列出顶级部门，不包括任何子部门信息
     *
     * @return List<Department> 所有不含子部门的部门列表
     */
    public List<Department> getAllDepartmentsWithOutChildren() {
        return departmentMapper.getAllDepartmentsWithOutChildren();  // 从数据库获取所有没有子部门的部门
    }
}
