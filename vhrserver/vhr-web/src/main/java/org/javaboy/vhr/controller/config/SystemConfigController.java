package org.javaboy.vhr.controller.config;

import org.javaboy.vhr.model.Menu;
import org.javaboy.vhr.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * SystemConfigController
 * 用于处理系统配置相关的接口请求，
 * 主要是获取当前登录用户可以访问的菜单列表。
 */
@RestController     //@Controller 和 @ResponseBody 的结合体，表示该类是一个控制器，并且返回的结果直接作为响应体
@RequestMapping("/system/config") // 接口统一路径前缀 /system/config
public class SystemConfigController {

    @Autowired
    MenuService menuService; // 注入菜单业务层，用于处理菜单相关逻辑

    /**
     * 获取当前登录 HR 用户的菜单列表
     * 请求路径: GET /system/config/menu
     *
     * @return 当前用户对应的菜单集合（List<Menu>）
     */
    @GetMapping("/menu")
    public List<Menu> getMenusByHrId() {
        // 调用业务层方法，根据当前登录用户 ID 查询该用户所拥有的菜单权限
        return menuService.getMenusByHrId();
    }
}
