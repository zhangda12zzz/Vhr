package org.javaboy.mailserver.receiver;

import com.rabbitmq.client.Channel;
import org.javaboy.vhr.model.Employee;
import org.javaboy.vhr.model.MailConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.mail.MailProperties;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.util.Date;

/**
 * 邮件接收者，接收消息并发送邮件
 */
@Component
public class MailReceiver {

    // 定义日志记录器
    public static final Logger logger = LoggerFactory.getLogger(MailReceiver.class);

    @Autowired
    JavaMailSender javaMailSender; // 注入JavaMailSender，发送邮件
    @Autowired
    MailProperties mailProperties; // 注入邮件配置
    @Autowired
    TemplateEngine templateEngine; // 注入Thymeleaf模板引擎
    @Autowired
    StringRedisTemplate redisTemplate; // 注入Redis模板，用于记录已发送邮件的消息ID

    /**
     * 使用@RabbitListener注解监听邮件队列，处理队列中的消息
     *
     * @param message 消息对象，包含员工信息
     * @param channel RabbitMQ的信道，用于确认消息
     * @throws IOException 如果消息处理失败
     */
    @RabbitListener(queues = MailConstants.MAIL_QUEUE_NAME)
    public void handler(Message message, Channel channel) throws IOException {
        // 从消息中获取员工信息
        Employee employee = (Employee) message.getPayload();
        // 获取消息头部中的交付标签（tag）和消息ID
        MessageHeaders headers = message.getHeaders();
        Long tag = (Long) headers.get(AmqpHeaders.DELIVERY_TAG);
        String msgId = (String) headers.get("spring_returned_message_correlation");

        // 检查Redis中是否已经处理过该消息，如果处理过则直接返回，避免重复消费
        if (redisTemplate.opsForHash().entries("mail_log").containsKey(msgId)) {
            logger.info(msgId + ":消息已经被消费");
            channel.basicAck(tag, false); // 确认消息已消费
            return;
        }

        // 创建并配置邮件内容
        MimeMessage msg = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(msg);
        try {
            // 设置邮件的收件人、发件人、主题、发送时间等信息
            helper.setTo(employee.getEmail());
            helper.setFrom(mailProperties.getUsername());
            helper.setSubject("入职欢迎");
            helper.setSentDate(new Date());

            // 使用Thymeleaf模板引擎生成邮件内容
            Context context = new Context();
            context.setVariable("name", employee.getName()); // 员工姓名
            context.setVariable("posName", employee.getPosition().getName()); // 员工职位
            context.setVariable("joblevelName", employee.getJobLevel().getName()); // 员工职级
            context.setVariable("departmentName", employee.getDepartment().getName()); // 员工部门
            String mail = templateEngine.process("mail", context); // 渲染邮件模板

            // 设置邮件内容并发送
            helper.setText(mail, true);
            javaMailSender.send(msg);

            // 将消息ID记录到Redis中，避免重复发送
            redisTemplate.opsForHash().put("mail_log", msgId, "javaboy");

            // 确认消息已成功消费
            channel.basicAck(tag, false);
            logger.info(msgId + ":邮件发送成功");

        } catch (MessagingException e) {
            // 如果邮件发送失败，则回退消息，并记录错误
            channel.basicNack(tag, false, true);
            e.printStackTrace();
            logger.error("邮件发送失败：" + e.getMessage());
        }
    }
}
