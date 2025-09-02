package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.MailSendLogMapper;
import org.javaboy.vhr.model.MailSendLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service  // 表示这是一个服务层组件，会被 Spring 扫描并注册为 Bean
public class MailSendLogService {

    @Autowired  // 自动注入 MailSendLogMapper，方便调用数据库操作方法
    MailSendLogMapper mailSendLogMapper;

    /**
     * 根据消息 ID 更新邮件发送日志的状态
     * @param msgId 消息的唯一 ID
     * @param status 要更新的状态值
     * @return 影响的行数（成功更新的记录数）
     */
    public Integer updateMailSendLogStatus(String msgId, Integer status) {
        return mailSendLogMapper.updateMailSendLogStatus(msgId, status);
    }

    /**
     * 新增一条邮件发送日志
     * @param mailSendLog 邮件发送日志对象
     * @return 影响的行数（插入成功的记录数）
     */
    public Integer insert(MailSendLog mailSendLog) {
        return mailSendLogMapper.insert(mailSendLog);
    }

    /**
     * 获取所有处于特定状态的邮件发送日志
     * @return 邮件发送日志列表
     */
    public List<MailSendLog> getMailSendLogsByStatus() {
        return mailSendLogMapper.getMailSendLogsByStatus();
    }

    /**
     * 根据消息 ID 和日期，更新邮件发送次数
     * @param msgId 消息的唯一 ID
     * @param date  发送时间
     * @return 影响的行数（更新成功的记录数）
     */
    public Integer updateCount(String msgId, Date date) {
        return mailSendLogMapper.updateCount(msgId, date);
    }
}
