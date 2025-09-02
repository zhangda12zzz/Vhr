package org.javaboy.vhr.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;   // 用于配置消息代理
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;   // 用于注册 WebSocket 连接点
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocket 配置类
 * <p>
 * 该配置类用于启用基于 STOMP 协议的 WebSocket 消息传输功能，
 * 支持持久化、双向、全双工通信，常见应用场景包括：
 * <ul>
 *   <li>消息通知</li>
 *   <li>聊天系统</li>
 *   <li>实时数据推送</li>
 * </ul>
 */
@Configuration
@EnableWebSocketMessageBroker // 启用并配置基于代理的 WebSocket 消息处理
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * 注册 STOMP 端点
     * <p>
     * 该端点是客户端连接 WebSocket 服务器的入口。
     *
     * @param registry STOMP 端点注册器
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws/ep") // 设置 WebSocket 服务端点 URL
                .setAllowedOrigins("http://localhost:8080") // 允许的跨域来源
                .withSockJS(); // 启用 SockJS 作为 WebSocket 的降级方案
    }

    /**
     * 配置消息代理
     * <p>
     * 消息代理负责在客户端之间路由消息。
     *
     * @param registry 消息代理注册器
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 启用内置的简单消息代理，支持点对点（queue）通信
        registry.enableSimpleBroker("/queue");

        // 说明：
        // 1. "/queue" 表示点对点消息
        // 2. "/topic" 可用于广播消息
        // 3. "/app" 前缀的消息会路由到 @MessageMapping 注解的方法，而不是直接发给代理
    }
}
