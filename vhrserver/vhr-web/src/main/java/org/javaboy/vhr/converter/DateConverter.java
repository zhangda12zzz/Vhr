package org.javaboy.vhr.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期格式转换器
 *
 * 功能：将字符串格式的日期自动转换为Java Date对象
 * 使用场景：在Spring MVC中，当Controller接收到字符串类型的日期参数时，
 *          会自动调用此转换器将其转换为Date类型，无需手动处理
 *
 * 示例：前端传入 "2019-11-20" 字符串，自动转换为Date对象
 *
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-11-20 8:08
 */
@Component  // 将此转换器注册为Spring Bean，框架会自动发现并使用
public class DateConverter implements Converter<String, Date> {

    /**
     * 日期格式化器，定义转换的日期格式
     * 注意：SimpleDateFormat不是线程安全的，在高并发环境下可能有问题
     */
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * 核心转换方法：将字符串转换为Date对象
     *
     * @param source 源字符串，格式必须为 yyyy-MM-dd（如：2019-11-20）
     * @return 转换后的Date对象，转换失败时返回null
     */
    @Override
    public Date convert(String source) {
        try {
            // 使用SimpleDateFormat解析字符串为Date对象
            return sdf.parse(source);
        } catch (ParseException e) {
            // 解析异常时打印错误信息
            e.printStackTrace();
        }
        // 转换失败返回null
        return null;
    }
}
