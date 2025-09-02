package org.javaboy.vhr.task;

import org.javaboy.vhr.model.Employee;
import org.javaboy.vhr.model.MailConstants;
import org.javaboy.vhr.model.MailSendLog;
import org.javaboy.vhr.service.EmployeeService;
import org.javaboy.vhr.service.MailSendLogService;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-30 8:15
 *
 * 邮件发送定时任务类，用于重新发送失败的邮件
 * 每隔10秒执行一次，检查发送失败的邮件并重新发送，最多重试3次，超过3次后标记为失败
 */
@Component   //标记为 Spring Bean 组件
public class MailSendTask {

    @Autowired
    MailSendLogService mailSendLogService;  // 注入邮件发送日志服务，用于记录邮件发送状态
    @Autowired
    RabbitTemplate rabbitTemplate;          // 注入 RabbitTemplate，用于发送消息到 RabbitMQ
    @Autowired
    EmployeeService employeeService;        // 注入员工服务，用于查询员工信息

    /**
     * 每隔10秒执行一次邮件重新发送任务
     * 任务逻辑：
     * 1. 查询状态为"发送失败"的邮件
     * 2. 如果该邮件重试次数大于等于3次，则将邮件状态设置为"发送失败"
     * 3. 如果该邮件重试次数小于3次，则重新发送邮件
     */
    @Scheduled(cron = "0/10 * * * * ?")   // 每隔10秒执行一次
    public void mailResendTask() {
        // 获取状态为"发送失败"的邮件日志
        List<MailSendLog> logs = mailSendLogService.getMailSendLogsByStatus();

        // 如果没有找到失败的邮件日志，直接返回
        if (logs == null || logs.size() == 0) {
            return;
        }

        // 遍历每一条失败的邮件日志
        logs.forEach(mailSendLog -> {
            // 如果邮件的重试次数大于等于3次，则标记为最终失败
            if (mailSendLog.getCount() >= 3) {
                mailSendLogService.updateMailSendLogStatus(mailSendLog.getMsgId(), 2); // 设置邮件为失败状态
            } else {
                // 否则，增加邮件重试次数并更新发送时间
                mailSendLogService.updateCount(mailSendLog.getMsgId(), new Date());

                // 查询员工信息
                Employee emp = employeeService.getEmployeeById(mailSendLog.getEmpId());

                // 通过 RabbitMQ 重新发送邮件
                // 将邮件消息发送到消息队列，设置邮件的唯一消息 ID，确保邮件发送唯一性和可追踪性
                rabbitTemplate.convertAndSend(MailConstants.MAIL_EXCHANGE_NAME,
                        MailConstants.MAIL_ROUTING_KEY_NAME, emp,
                        new CorrelationData(mailSendLog.getMsgId()));
            }
        });
    }
}
