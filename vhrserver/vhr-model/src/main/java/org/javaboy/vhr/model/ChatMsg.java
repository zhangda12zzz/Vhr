package org.javaboy.vhr.model;

import java.util.Date;

/**
 * ChatMsg 类表示一条聊天消息。
 * 包含了消息的发送者、接收者、内容、发送时间等信息。
 */
public class ChatMsg {

    // 消息的发送者
    private String from;

    // 消息的接收者
    private String to;

    // 消息的内容
    private String content;

    // 消息发送的时间
    private Date date;

    // 发送者的昵称
    private String fromNickname;

    /**
     * 获取发送者的昵称
     *
     * @return 发送者的昵称
     */
    public String getFromNickname() {
        return fromNickname;
    }

    /**
     * 设置发送者的昵称
     *
     * @param fromNickname 发送者的昵称
     */
    public void setFromNickname(String fromNickname) {
        this.fromNickname = fromNickname;
    }

    /**
     * 获取消息的发送者
     *
     * @return 发送者用户名
     */
    public String getFrom() {
        return from;
    }

    /**
     * 设置消息的发送者
     *
     * @param from 发送者用户名
     */
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * 获取消息的接收者
     *
     * @return 接收者用户名
     */
    public String getTo() {
        return to;
    }

    /**
     * 设置消息的接收者
     *
     * @param to 接收者用户名
     */
    public void setTo(String to) {
        this.to = to;
    }

    /**
     * 获取消息的内容
     *
     * @return 消息内容
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置消息的内容
     *
     * @param content 消息内容
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * 获取消息的发送时间
     *
     * @return 消息的发送时间
     */
    public Date getDate() {
        return date;
    }

    /**
     * 设置消息的发送时间
     *
     * @param date 消息发送时间
     */
    public void setDate(Date date) {
        this.date = date;
    }
}
