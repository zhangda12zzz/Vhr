package org.javaboy.vhr.utils;

import org.javaboy.vhr.model.Hr;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-24 8:11
 *
 * 工具类：用于获取当前登录的 Hr 用户信息
 */
public class HrUtils {

    /**
     * 获取当前登录的 Hr 对象
     *
     * SecurityContextHolder 是 Spring Security 提供的安全上下文，
     * 其中保存了当前认证（Authentication）信息。
     *
     * @return 返回当前登录的 Hr 用户对象
     */
    public static Hr getCurrentHr() {
        // 从 Spring Security 上下文中获取 Authentication，
        // 再从 Authentication 中获取当前登录用户的主体对象（Principal），
        // 强制转换成 Hr 类型并返回。
        return ((Hr) SecurityContextHolder.getContext().getAuthentication().getPrincipal());
    }
}
