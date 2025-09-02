package org.javaboy.vhr.controller;

import org.javaboy.vhr.model.ChatMsg;
import org.javaboy.vhr.model.Hr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.Date;

/**
 * WebSocket消息控制器
 * 处理实时聊天消息的发送和转发
 */
@Controller
public class WsController {

    /**
     * Spring消息模板，用于发送WebSocket消息
     * SimpMessagingTemplate是Spring WebSocket提供的消息发送工具
     * 可以向指定用户或广播消息
     */
    @Autowired
    SimpMessagingTemplate simpMessagingTemplate;

    /**
     * 处理聊天消息
     *
     * @MessageMapping("/ws/chat")
     * - 映射客户端发送到"/app/ws/chat"的消息（"/app"是默认前缀）
     * - 当客户端通过WebSocket发送消息到这个地址时，会调用此方法
     *
     * @param authentication Spring Security认证对象，包含当前登录用户信息
     * @param chatMsg 客户端发送的聊天消息对象，包含消息内容、接收方等信息
     */
    @MessageMapping("/ws/chat")
    public void handleMsg(Authentication authentication, ChatMsg chatMsg) {
        // 从认证对象中获取当前登录的HR用户信息
        Hr hr = (Hr) authentication.getPrincipal();

        // 用户编辑的内容（应该从前端传来）
        // chatMsg.getContent() - 用户输入的聊天内容
        // chatMsg.getTo() - 用户选择的接收方

        // 设置消息发送方信息
        chatMsg.setFrom(hr.getUsername());        // 设置发送方用户名
        chatMsg.setFromNickname(hr.getName());    // 设置发送方昵称
        chatMsg.setDate(new Date());              // 设置消息发送时间

        /**
         * 向特定用户发送消息
         * convertAndSendToUser方法参数说明：
         * - chatMsg.getTo(): 接收消息的用户名
         * - "/queue/chat": 客户端订阅的目标地址
         * - chatMsg: 要发送的消息对象
         *
         * 实际发送路径为: /user/{username}/queue/chat
         * 只有指定的接收方用户能够收到这条消息
         */
        simpMessagingTemplate.convertAndSendToUser(chatMsg.getTo(), "/queue/chat", chatMsg);
    }
}
