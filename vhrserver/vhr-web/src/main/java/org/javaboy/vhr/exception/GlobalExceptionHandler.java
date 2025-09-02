package org.javaboy.vhr.exception;

import org.javaboy.vhr.model.RespBean;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-01 16:53
 *
 * 全局异常处理器类，用于捕捉数据库相关的异常并返回统一的响应。
 */
@RestControllerAdvice // 注解，表示该类是一个全局的异常处理器，能够捕捉所有控制器抛出的异常
public class GlobalExceptionHandler {

    /**
     * 处理 SQLException 异常，特别是 SQLIntegrityConstraintViolationException（违反数据库完整性约束异常）。
     *
     * @param e SQLException 异常对象
     * @return 返回 RespBean 对象，封装了错误信息。
     */
    @ExceptionHandler(SQLException.class) // 当发生 SQLException 异常时，调用此方法处理
    public RespBean sqlException(SQLException e) {

        // 判断是否为 SQLIntegrityConstraintViolationException 异常
        if (e instanceof SQLIntegrityConstraintViolationException) {
            // 若是违反完整性约束的异常，返回自定义错误信息
            return RespBean.error("该数据有关联数据，操作失败!");
        }

        // 对于其他 SQL 异常，返回数据库异常信息
        return RespBean.error("数据库异常，操作失败!");
    }
}
