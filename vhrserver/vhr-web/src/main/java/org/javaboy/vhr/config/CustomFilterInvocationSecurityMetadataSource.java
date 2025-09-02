package org.javaboy.vhr.config;

import org.javaboy.vhr.model.Menu;
import org.javaboy.vhr.model.Role;
import org.javaboy.vhr.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Collection;
import java.util.List;

/**
 * CustomFilterInvocationSecurityMetadataSource 类实现了 Spring Security 的 FilterInvocationSecurityMetadataSource 接口，
 * 主要功能是根据请求的 URL，判断该 URL 需要哪些角色的权限才能访问。
 *
 * 该类通过获取请求的 URL，然后匹配相应的菜单项，进而根据菜单配置获取所需角色列表，用于权限控制。
 */
@Component    // 将该类注册为 Spring 的 Bean，可以被自动注入
public class CustomFilterInvocationSecurityMetadataSource implements FilterInvocationSecurityMetadataSource {

    // 注入菜单服务，用于获取菜单与角色的对应关系
    @Autowired
    MenuService menuService;

    // 用于 URL 路径匹配
    AntPathMatcher antPathMatcher = new AntPathMatcher();

    /**
     * 根据请求的 URL 获取该请求所需的角色列表
     *
     * @param object FilterInvocation 对象，包含了请求的 URL
     * @return 当前 URL 对应的角色集合（ConfigAttribute）
     */
    @Override
    public Collection<ConfigAttribute> getAttributes(Object object) throws IllegalArgumentException {
        // 获取请求的 URL
        String requestUrl = ((FilterInvocation) object).getRequestUrl();

        // 获取所有菜单项及其对应的角色列表
        List<Menu> menus = menuService.getAllMenusWithRole();

        // 遍历所有菜单，查找匹配当前请求的 URL
        for (Menu menu : menus) {
            // 如果请求的 URL 与菜单的 URL 匹配
            if (antPathMatcher.match(menu.getUrl(), requestUrl)) {
                // 获取该菜单对应的角色
                List<Role> roles = menu.getRoles();

                // 将角色名称放入一个字符串数组
                String[] str = new String[roles.size()];
                for (int i = 0; i < roles.size(); i++) {
                    str[i] = roles.get(i).getName();  // 提取角色名称
                }

                // 返回对应角色的权限配置（SecurityConfig.createList 用于生成多个角色的配置）
                return SecurityConfig.createList(str);
            }
        }

        // 如果没有匹配的菜单，则默认返回 "ROLE_LOGIN"，表示该 URL 只需要登录权限即可访问
        return SecurityConfig.createList("ROLE_LOGIN");
    }

    /**
     * 返回系统中所有可能的权限属性。
     *
     * @return 所有权限的配置（此处返回 null，表示未实现）
     */
    @Override
    public Collection<ConfigAttribute> getAllConfigAttributes() {
        return null; // 不实现此功能
    }

    /**
     * 表示该类支持的类型，这里返回 true，表示支持所有类型的请求
     *
     * @param clazz 要检查的类
     * @return true，表示该类支持所有类型的请求
     */
    @Override
    public boolean supports(Class<?> clazz) {
        return true; // 支持所有类型
    }
}
