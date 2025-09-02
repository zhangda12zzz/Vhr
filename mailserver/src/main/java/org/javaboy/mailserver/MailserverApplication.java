package org.javaboy.mailserver;

import org.javaboy.vhr.model.MailConstants;
import org.springframework.amqp.core.Queue;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * 邮件服务器应用主类
 * 这个类启动了整个 Spring Boot 应用并创建了与 RabbitMQ 的队列连接
 */
@SpringBootApplication   // 标记该类为 Spring Boot 启动类
public class MailserverApplication {

    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        SpringApplication.run(MailserverApplication.class, args);
    }

    /**
     * 配置 RabbitMQ 队列
     * 在此方法中创建了一个队列，名称由 MailConstants 定义
     * 此队列用于接收待发送的邮件信息
     *
     * @return 返回一个队列对象
     */
    @Bean
    Queue queue() {
        // 创建并返回一个 RabbitMQ 队列
        return new Queue(MailConstants.MAIL_QUEUE_NAME);
    }
}
