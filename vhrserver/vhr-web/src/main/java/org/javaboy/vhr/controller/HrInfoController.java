package org.javaboy.vhr.controller;

import org.javaboy.vhr.config.FastDFSUtils;
import org.javaboy.vhr.model.Hr;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.HrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @时间 2020-03-01 13:07
 *
 * 这个控制器主要用于处理 HR（人力资源用户）的个人信息相关操作：
 * 1. 获取当前登录用户信息
 * 2. 修改个人信息
 * 3. 修改密码
 * 4. 上传/更新用户头像
 */
@RestController
public class HrInfoController {

    // 注入 HrService，用于操作 HR 用户信息（数据库更新）
    @Autowired
    HrService hrService;

    // 读取配置文件中的 fastdfs.nginx.host，用于拼接文件访问地址
    @Value("${fastdfs.nginx.host}")
    String nginxHost;

    /**
     * 获取当前登录用户的信息
     * @param authentication Spring Security 自动注入的认证信息
     * @return 当前登录的 Hr 对象
     */
    @GetMapping("/hr/info")
    public Hr getCurrentHr(Authentication authentication) {
        // 从认证对象中取出当前登录用户（强转为 Hr 类型）
        return ((Hr) authentication.getPrincipal());
    }

    /**
     * 更新当前 HR 用户的基本信息
     * @param hr 前端传递的 HR 对象（包含修改后的信息）
     * @param authentication 当前登录用户的认证信息
     * @return 操作结果 RespBean
     */
    @PutMapping("/hr/info")
    public RespBean updateHr(@RequestBody Hr hr, Authentication authentication) {
        // 如果更新成功
        if (hrService.updateHr(hr) == 1) {
            // 更新 Spring Security 中的用户信息，保持和数据库同步
            SecurityContextHolder.getContext().setAuthentication(
                    new UsernamePasswordAuthenticationToken(
                            hr,
                            // 密码
                            authentication.getCredentials(),
                            // 权限
                            authentication.getAuthorities())
            );
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 修改 HR 用户密码
     * @param info 前端传来的 Map 包含：旧密码 oldpass、新密码 pass、用户 ID hrid
     * @return 操作结果 RespBean
     */
    @PutMapping("/hr/pass")
    public RespBean updateHrPasswd(@RequestBody Map<String, Object> info) {
        String oldpass = (String) info.get("oldpass"); // 旧密码
        String pass = (String) info.get("pass");       // 新密码
        Integer hrid = (Integer) info.get("hrid");     // 用户 ID

        // 调用 service 更新密码
        if (hrService.updateHrPasswd(oldpass, pass, hrid)) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 上传并更新 HR 用户头像
     * @param file 前端上传的头像文件
     * @param id 当前用户 ID
     * @param authentication 当前登录用户信息
     * @return 操作结果 RespBean
     */
    @PostMapping("/hr/userface")
    public RespBean updateHrUserface(MultipartFile file, Integer id, Authentication authentication) {
        // 上传文件到 FastDFS，并获取文件存储 ID
        String fileId = FastDFSUtils.upload(file);

        // 拼接完整的文件访问 URL
        String url = nginxHost + fileId;

        // 更新数据库中该用户的头像路径
        if (hrService.updateUserface(url, id) == 1) {
            // 更新 Security 上下文中的用户信息
            Hr hr = (Hr) authentication.getPrincipal();
            hr.setUserface(url);
            SecurityContextHolder.getContext().setAuthentication(
                    new UsernamePasswordAuthenticationToken(
                            hr,
                            authentication.getCredentials(),
                            authentication.getAuthorities())
            );
            return RespBean.ok("更新成功!", url);
        }
        return RespBean.error("更新失败!");
    }
}
