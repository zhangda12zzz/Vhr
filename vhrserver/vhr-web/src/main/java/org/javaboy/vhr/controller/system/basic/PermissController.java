package org.javaboy.vhr.controller.system.basic;

import org.javaboy.vhr.model.Menu;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.model.Role;
import org.javaboy.vhr.service.MenuService;
import org.javaboy.vhr.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限管理控制器
 * 负责角色、菜单（权限）相关的增删改查接口
 *
 * @作者 江南一点雨
 * @时间 2019-10-01
 */
@RestController
@RequestMapping("/system/basic/permiss") // 统一接口前缀
public class PermissController {
    @Autowired
    RoleService roleService;   // 注入角色服务层
    @Autowired
    MenuService menuService;   // 注入菜单服务层

    /**
     * 获取所有角色
     * GET /system/basic/permiss/
     * @return List<Role>
     */
    @GetMapping("/")
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    /**
     * 获取所有菜单（权限点）
     * GET /system/basic/permiss/menus
     * @return List<Menu>
     */
    @GetMapping("/menus")
    public List<Menu> getAllMenus() {
        return menuService.getAllMenus();
    }

    /**
     * 根据角色 ID 获取该角色拥有的菜单 ID
     * GET /system/basic/permiss/mids/{rid}
     * @param rid 角色 ID
     * @return List<Integer> 菜单 ID 集合
     */
    @GetMapping("/mids/{rid}")
    public List<Integer> getMidsByRid(@PathVariable Integer rid) {
        return menuService.getMidsByRid(rid);
    }

    /**
     * 更新角色的菜单权限
     * PUT /system/basic/permiss/
     * @param rid 角色 ID
     * @param mids 菜单 ID 数组
     * @return RespBean 成功或失败信息
     */
    @PutMapping("/")
    public RespBean updateMenuRole(Integer rid, Integer[] mids) {
        if (menuService.updateMenuRole(rid, mids)) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 添加新角色
     * POST /system/basic/permiss/role
     * @param role 角色对象（请求体 JSON）
     * @return RespBean 成功或失败信息
     */
    @PostMapping("/role")
    public RespBean addRole(@RequestBody Role role) {
        if (roleService.addRole(role) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    /**
     * 根据角色 ID 删除角色
     * DELETE /system/basic/permiss/role/{rid}
     * @param rid 角色 ID
     * @return RespBean 成功或失败信息
     */
    @DeleteMapping("/role/{rid}")
    public RespBean deleteRoleById(@PathVariable Integer rid) {
        if (roleService.deleteRoleById(rid) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }
}
