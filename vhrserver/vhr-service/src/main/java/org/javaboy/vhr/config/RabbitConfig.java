package org.javaboy.vhr.config;

import org.javaboy.vhr.model.MailConstants;
import org.javaboy.vhr.service.MailSendLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 配置邮件消息队列
 * <p>
 * 当需要发送邮件时，业务代码只需将邮件内容发送到 RabbitMQ 消息队列，队列确保邮件消息被可靠投递到邮件处理服务。
 * 专门的邮件处理服务从队列中获取邮件发送消息并处理实际的邮件发送任务。
 * 通过数据库记录邮件发送的状态，确保邮件消息不会丢失。
 * </p>
 */
@Configuration // Spring 配置类，定义和配置 Bean
public class RabbitConfig {

    // 定义日志记录器
    public final static Logger logger = LoggerFactory.getLogger(RabbitConfig.class);

    @Autowired
    CachingConnectionFactory cachingConnectionFactory; // 注入 RabbitMQ 连接工厂

    @Autowired
    MailSendLogService mailSendLogService; // 注入邮件发送日志服务

    /**
     * 配置 RabbitTemplate 实例，负责与 RabbitMQ 进行消息交互
     * <p>
     * RabbitTemplate 是与 RabbitMQ 交互的核心类，它用于发送消息、接收消息、处理回调等功能。
     * </p>
     *
     * @return 配置好的 RabbitTemplate 实例
     */
    @Bean
    RabbitTemplate rabbitTemplate() {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(cachingConnectionFactory);

        // 设置消息发送到交换机后的确认回调
        rabbitTemplate.setConfirmCallback((data, ack, cause) -> {
            String msgId = data.getId(); // 获取消息ID
            if (ack) {
                // 消息发送成功
                logger.info(msgId + ": 消息发送成功");
                mailSendLogService.updateMailSendLogStatus(msgId, 1); // 更新数据库记录，标记消息投递成功
            } else {
                // 消息发送失败
                logger.info(msgId + ": 消息发送失败");
            }
        });

        // 设置消息从交换机发送到队列的回调
        rabbitTemplate.setReturnCallback((msg, repCode, repText, exchange, routingkey) -> {
            // 处理消息发送失败的情况
            logger.info("消息发送失败");
        });

        return rabbitTemplate;
    }

    /**
     * 配置持久化的邮件队列
     * <p>
     * 使用队列存储待发送的邮件消息，确保消息在 RabbitMQ 重启时不会丢失。
     * </p>
     *
     * @return 配置好的邮件队列实例
     */
    @Bean
    Queue mailQueue() {
        return new Queue(MailConstants.MAIL_QUEUE_NAME, true); // 设置队列持久化
    }

    /**
     * 配置持久化的直连交换机
     * <p>
     * 交换机负责根据路由键将消息路由到相应的队列，设置交换机持久化确保交换机配置在 RabbitMQ 重启后不丢失。
     * </p>
     *
     * @return 配置好的直连交换机实例
     */
    @Bean
    DirectExchange mailExchange() {
        return new DirectExchange(MailConstants.MAIL_EXCHANGE_NAME, true, false); // 设置交换机持久化
    }

    /**
     * 配置队列和交换机的绑定关系
     * <p>
     * 将队列与交换机进行绑定，绑定时指定路由键，确保消息通过正确的路由键投递到对应的队列。
     * </p>
     *
     * @return 配置好的绑定关系
     */
    @Bean
    Binding mailBinding() {
        return BindingBuilder.bind(mailQueue()) // 将邮件队列绑定到交换机
                .to(mailExchange()) // 指定交换机
                .with(MailConstants.MAIL_ROUTING_KEY_NAME); // 设置路由键
    }

}
