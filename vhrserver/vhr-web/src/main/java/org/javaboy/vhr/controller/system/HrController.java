package org.javaboy.vhr.controller.system;

import org.javaboy.vhr.model.Hr;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.model.Role;
import org.javaboy.vhr.service.HrService;
import org.javaboy.vhr.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * HrController
 * 主要用于后台管理系统中对 HR（用户）信息的管理，包括：
 * 1. 查询 HR 列表（可带关键字搜索）
 * 2. 更新 HR 信息
 * 3. 获取所有角色
 * 4. 更新用户的角色
 * 5. 删除用户
 */
@RestController
@RequestMapping("/system/hr") // 定义统一的接口路径前缀
public class HrController {

    @Autowired
    HrService hrService;   // 注入 HR 业务逻辑服务

    @Autowired
    RoleService roleService; // 注入角色业务逻辑服务

    /**
     * 查询所有 HR 用户（支持关键字模糊查询）
     * 请求：GET /system/hr/?keywords=xxx
     * @param keywords 搜索关键字，可以为 null
     * @return 符合条件的 HR 用户列表
     */
    @GetMapping("/")
    public List<Hr> getAllHrs(String keywords) {
        return hrService.getAllHrs(keywords);
    }

    /**
     * 更新 HR 用户基本信息
     * 请求：PUT /system/hr/
     * @param hr 前端传递的 HR 对象（包含更新后的信息）
     * @return 操作结果 RespBean
     */
    @PutMapping("/")
    public RespBean updateHr(@RequestBody Hr hr) {
        if (hrService.updateHr(hr) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 获取系统中的所有角色
     * 请求：GET /system/hr/roles
     * @return 角色列表
     */
    @GetMapping("/roles")
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    /**
     * 更新某个 HR 用户的角色
     * 请求：PUT /system/hr/role
     * @param hrid HR 用户 ID
     * @param rids 角色 ID 数组
     * @return 操作结果 RespBean
     */
    @PutMapping("/role")
    public RespBean updateHrRole(Integer hrid, Integer[] rids) {
        if (hrService.updateHrRole(hrid, rids)) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 删除某个 HR 用户
     * 请求：DELETE /system/hr/{id}
     * @param id HR 用户 ID（路径参数）
     * @return 操作结果 RespBean
     */
    @DeleteMapping("/{id}")
    public RespBean deleteHrById(@PathVariable Integer id) {
        if (hrService.deleteHrById(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }
}
