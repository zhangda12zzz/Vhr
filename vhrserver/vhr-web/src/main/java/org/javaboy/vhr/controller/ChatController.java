package org.javaboy.vhr.controller;

import org.javaboy.vhr.model.Hr;
import org.javaboy.vhr.service.HrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * ChatController 用于处理聊天相关的接口请求
 * 目前只有一个接口：获取所有 HR 用户（排除当前登录用户）
 */
@RestController // 表示这是一个 RESTful 风格的控制器，返回的都是 JSON 数据
@RequestMapping("/chat") // 定义统一的请求路径前缀
public class ChatController {

    // 注入 HrService，用来操作 Hr（人力资源用户）的数据
    @Autowired
    HrService hrService;

    /**
     * 获取所有 HR 用户列表（不包含当前登录的用户）
     * @return List<Hr> 返回一个 HR 用户集合
     */
    @GetMapping("/hrs") // GET 请求，路径为 /chat/hrs
    public List<Hr> getAllHrs() {
        // 调用 HrService，获取所有除当前登录用户外的 HR 列表
        return hrService.getAllHrsExceptCurrentHr();
    }
}
