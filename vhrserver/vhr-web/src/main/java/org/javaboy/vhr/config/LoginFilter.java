package org.javaboy.vhr.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.javaboy.vhr.model.Hr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @作者 江南一点雨
 * @微信公众号 江南一点雨
 * @网站 http://www.javaboy.org
 * @微信 a_java_boy
 * @GitHub https://github.com/lenve
 * @Gitee https://gitee.com/lenve
 *
 * 自定义登录过滤器：处理 JSON 登录数据并校验验证码
 * 继承 UsernamePasswordAuthenticationFilter，用于替换默认表单登录逻辑
 */
public class LoginFilter extends UsernamePasswordAuthenticationFilter {

    // 用于管理和追踪用户会话（可实现限制同一账号同时在线数量等功能）
    @Autowired
    SessionRegistry sessionRegistry;

    /**
     * 尝试认证用户（核心登录逻辑）
     * 重写父类方法，用于支持 JSON 格式登录请求，并增加验证码校验
     */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        // 只允许 POST 请求，否则抛出异常
        if (!request.getMethod().equals("POST")) {
            throw new AuthenticationServiceException(
                    "Authentication method not supported: " + request.getMethod());
        }

        // 从 Session 中获取验证码（服务器端生成的验证码）
        String verify_code = (String) request.getSession().getAttribute("verify_code");

        // 判断请求是否为 JSON 格式（前端可能用 JSON 方式提交）
        if (request.getContentType().contains(MediaType.APPLICATION_JSON_VALUE) || request.getContentType().contains(MediaType.APPLICATION_JSON_UTF8_VALUE)) {
            Map<String, String> loginData = new HashMap<>();
            try {
                // 解析 JSON 请求体，将其转换为 Map
                loginData = new ObjectMapper().readValue(request.getInputStream(), Map.class);
            } catch (IOException e) {
                // 忽略异常（这里不抛出，是因为即使 JSON 解析失败也会进入 finally 处理验证码）
            } finally {
                // 提取验证码并进行校验
                String code = loginData.get("code");
                checkCode(response, code, verify_code);
            }

            // 从 JSON 数据中获取用户名和密码
            String username = loginData.get(getUsernameParameter());
            String password = loginData.get(getPasswordParameter());
            if (username == null) {
                username = "";
            }
            if (password == null) {
                password = "";
            }

            // 去除用户名两端的空格
            username = username.trim();

            // 封装成 Spring Security 的认证请求对象
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(
                    username, password);

            // 设置请求的额外信息（如 IP、Session ID 等）
            setDetails(request, authRequest);

            // 创建一个 Hr（用户对象）用于注册 Session
            Hr principal = new Hr();
            principal.setUsername(username);
            sessionRegistry.registerNewSession(request.getSession(true).getId(), principal);

            // 调用认证管理器进行身份验证
            return this.getAuthenticationManager().authenticate(authRequest);
        } else {
            // 如果不是 JSON 格式（可能是表单提交），直接从参数中取验证码
            checkCode(response, request.getParameter("code"), verify_code);
            // 调用父类的表单登录逻辑
            return super.attemptAuthentication(request, response);
        }
    }

    /**
     * 校验验证码
     * @param resp HTTP 响应对象
     * @param code 用户输入的验证码
     * @param verify_code 服务器存储的验证码
     */
    public void checkCode(HttpServletResponse resp, String code, String verify_code) {
        if (code == null || verify_code == null || "".equals(code) ||
                !verify_code.toLowerCase().equals(code.toLowerCase())) {
            // 验证码为空或不匹配时，抛出认证异常
            throw new AuthenticationServiceException("验证码不正确");
        }
    }
}
