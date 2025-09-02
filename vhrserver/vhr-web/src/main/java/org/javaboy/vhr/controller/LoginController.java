package org.javaboy.vhr.controller;

import org.javaboy.vhr.config.VerificationCode;
import org.javaboy.vhr.model.RespBean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-09-21 21:15
 *
 * 登录控制器，处理用户登录相关的请求
 */
@RestController // 声明为REST控制器，所有方法返回数据而非视图
public class LoginController {

    /**
     * 处理登录请求
     * 当用户访问/login且未登录时，返回错误提示信息
     * @return RespBean 包含错误信息的响应对象
     */
    @GetMapping("/login")
    public RespBean login() {
        return RespBean.error("尚未登录，请登录!");
    }

    /**
     * 生成并返回验证码图片
     * 该方法会生成一个验证码图片，并将验证码文本存储到session中，
     * 然后将图片通过响应输出流返回给客户端
     * @param request HttpServletRequest对象，用于获取session
     * @param resp HttpServletResponse对象，用于输出图片流
     * @throws IOException 当图片输出发生IO异常时抛出
     */
    @GetMapping("/verifyCode")
    public void verifyCode(HttpServletRequest request, HttpServletResponse resp) throws IOException {
        // 创建验证码对象
        VerificationCode code = new VerificationCode();
        // 获取验证码图片
        BufferedImage image = code.getImage();
        // 获取验证码文本内容
        String text = code.getText();
        // 获取或创建session(true表示如果session不存在则创建)
        HttpSession session = request.getSession(true);
        // 将验证码文本存储到session中，属性名为"verify_code"
        session.setAttribute("verify_code", text);
        // 将验证码图片通过响应输出流输出到客户端
        VerificationCode.output(image, resp.getOutputStream());
    }
}