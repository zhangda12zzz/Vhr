package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.MenuMapper;
import org.javaboy.vhr.mapper.MenuRoleMapper;
import org.javaboy.vhr.model.Hr;
import org.javaboy.vhr.model.Menu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 菜单业务逻辑层
 * <p>
 * 主要职责：
 * 1. 根据用户 ID 获取对应权限菜单
 * 2. 获取所有菜单及其角色信息（用于权限管理）
 * 3. 获取所有菜单（不带角色信息）
 * 4. 根据角色 ID 查询已分配的菜单 ID
 * 5. 更新角色的菜单分配情况
 * </p>
 *
 * 使用缓存优化菜单查询性能。
 */
@Service
@CacheConfig(cacheNames = "menus_cache") // 统一指定缓存名称，避免重复声明
public class MenuService {

    @Autowired
    MenuMapper menuMapper; // 菜单数据访问对象

    @Autowired
    MenuRoleMapper menuRoleMapper; // 菜单-角色关联数据访问对象

    /**
     * 获取当前登录用户的菜单
     * <p>
     * 根据当前登录用户的 HR ID，查询该用户可以访问的菜单。
     * </p>
     *
     * @return 当前用户可访问的菜单列表
     */
    public List<Menu> getMenusByHrId() {
        // 从 Spring Security 中获取当前登录用户
        Hr hr = (Hr) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return menuMapper.getMenusByHrId(hr.getId());
    }

    /**
     * 获取所有菜单及其角色信息
     * <p>
     * 使用缓存，避免频繁查询数据库，提高性能。
     * </p>
     *
     * @return 菜单及角色列表
     */
    @Cacheable
    public List<Menu> getAllMenusWithRole() {
        return menuMapper.getAllMenusWithRole();
    }

    /**
     * 获取系统中的所有菜单（不包含角色信息）
     *
     * @return 菜单列表
     */
    public List<Menu> getAllMenus() {
        return menuMapper.getAllMenus();
    }

    /**
     * 根据角色 ID 获取已分配的菜单 ID 集合
     *
     * @param rid 角色 ID
     * @return 菜单 ID 列表
     */
    public List<Integer> getMidsByRid(Integer rid) {
        return menuMapper.getMidsByRid(rid);
    }

    /**
     * 更新角色的菜单分配
     * <p>
     * 先删除该角色原有的菜单，再批量插入新的菜单。
     * 使用事务保证操作的原子性。
     * </p>
     *
     * @param rid  角色 ID
     * @param mids 菜单 ID 数组
     * @return 如果更新成功返回 true，否则返回 false
     */
    @Transactional       //标记成事务性操作
    public boolean updateMenuRole(Integer rid, Integer[] mids) {
        // 删除该角色原有的菜单绑定
        menuRoleMapper.deleteByRid(rid);
        // 如果没有新菜单，则直接返回 true
        if (mids == null || mids.length == 0) {
            return true;
        }
        // 插入新的菜单绑定记录
        Integer result = menuRoleMapper.insertRecord(rid, mids);
        // 判断插入的记录数是否等于菜单数组长度
        return result == mids.length;
    }
}
