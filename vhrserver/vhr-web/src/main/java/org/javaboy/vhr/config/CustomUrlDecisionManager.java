package org.javaboy.vhr.config;

import org.springframework.security.access.AccessDecisionManager;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;

/**
 * 自定义权限决策管理器 CustomUrlDecisionManager
 * 实现了 Spring Security 的 AccessDecisionManager 接口
 * 用于在用户访问某个资源（URL）时，判断当前用户是否具备访问该资源所需的权限。
 */
@Component
public class CustomUrlDecisionManager implements AccessDecisionManager {

    /**
     * 核心方法：做出访问控制决策
     *
     * @param authentication  当前用户的认证信息（包含用户的权限/角色）
     * @param object          被访问的对象（通常是 FilterInvocation，即当前请求对象）
     * @param configAttributes 该资源（URL）所需的权限（在 FilterInvocationSecurityMetadataSource 中配置）
     *
     * @throws AccessDeniedException                如果权限不足，抛出该异常
     * @throws InsufficientAuthenticationException  如果认证信息不足，抛出该异常
     */
    @Override
    public void decide(Authentication authentication, Object object, Collection<ConfigAttribute> configAttributes)
            throws AccessDeniedException, InsufficientAuthenticationException {
        // 遍历当前请求需要的所有角色
        for (ConfigAttribute configAttribute : configAttributes) {
            // 获取访问该资源所需的角色
            String needRole = configAttribute.getAttribute();

            // 如果资源只要求用户登录（即 ROLE_LOGIN），不需要特定角色
            if ("ROLE_LOGIN".equals(needRole)) {
                // 如果当前用户是匿名用户（未登录）
                if (authentication instanceof AnonymousAuthenticationToken) {
                    throw new AccessDeniedException("尚未登录，请登录!");
                } else {
                    // 用户已登录，直接放行
                    return;
                }
            }

            // 获取当前用户所具备的权限（角色）
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

            // 遍历用户拥有的权限，与资源所需权限进行匹配
            for (GrantedAuthority authority : authorities) {
                if (authority.getAuthority().equals(needRole)) {
                    // 用户拥有访问该资源的角色，放行
                    return;
                }
            }
        }

        // 如果遍历完仍未匹配到所需权限，则说明权限不足
        throw new AccessDeniedException("权限不足，请联系管理员!");
    }

    /**
     * 是否支持传入的 ConfigAttribute
     * 这里返回 true，表示所有 ConfigAttribute 都支持
     */
    @Override
    public boolean supports(ConfigAttribute attribute) {
        return true;
    }

    /**
     * 是否支持指定类型的安全对象（比如 FilterInvocation）
     * 这里返回 true，表示支持所有类型
     */
    @Override
    public boolean supports(Class<?> clazz) {
        return true;
    }
}
