package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.NationMapper;
import org.javaboy.vhr.model.Nation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-11-03 23:20
 *
 * NationService —— 民族信息的服务层
 * 主要负责民族数据的业务处理（调用 Mapper 层进行数据库操作）
 */
@Service   // 将该类注册为 Spring 的服务组件，方便依赖注入
public class NationService {
    @Autowired
    NationMapper nationMapper;   // 自动注入 NationMapper，负责与数据库交互

    /**
     * 获取所有民族信息
     *
     * @return List<Nation> 返回所有民族对象的列表
     */
    public List<Nation> getAllNations() {
        // 调用 Mapper 层方法，从数据库中查询所有民族数据
        return nationMapper.getAllNations();
    }
}
