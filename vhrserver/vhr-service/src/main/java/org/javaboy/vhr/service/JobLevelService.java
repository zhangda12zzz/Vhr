package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.JobLevelMapper;
import org.javaboy.vhr.model.JobLevel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-01 18:00
 *
 * 该类是职位等级的服务层，负责处理与职位等级相关的业务逻辑
 */
@Service    // 服务类注解，Spring 会自动将其注册为 Bean，便于依赖注入
public class JobLevelService {
    @Autowired
    JobLevelMapper jobLevelMapper;  // 自动注入 JobLevelMapper，用于数据库交互

    /**
     * 获取所有职位等级
     *
     * @return List<JobLevel> 所有职位等级的列表
     */
    public List<JobLevel> getAllJobLevels() {
        // 调用 JobLevelMapper 获取所有职位等级
        return jobLevelMapper.getAllJobLevels();
    }

    /**
     * 添加新的职位等级
     * 在添加职位等级时，会设置创建日期并启用该职位等级
     *
     * @param jobLevel 要添加的职位等级对象
     * @return Integer 返回插入操作的结果，通常是影响的行数
     */
    public Integer addJobLevel(JobLevel jobLevel) {
        jobLevel.setCreateDate(new Date());  // 设置创建日期为当前时间
        jobLevel.setEnabled(true);  // 默认启用该职位等级
        // 调用 JobLevelMapper 插入职位等级到数据库
        return jobLevelMapper.insertSelective(jobLevel);
    }

    /**
     * 更新职位等级
     * 根据职位等级的 ID 更新其属性
     *
     * @param jobLevel 要更新的职位等级对象
     * @return Integer 返回更新操作的结果，通常是影响的行数
     */
    public Integer updateJobLevelById(JobLevel jobLevel) {
        // 调用 JobLevelMapper 更新指定职位等级的属性
        return jobLevelMapper.updateByPrimaryKeySelective(jobLevel);
    }

    /**
     * 删除指定的职位等级
     *
     * @param id 要删除的职位等级 ID
     * @return Integer 返回删除操作的结果，通常是影响的行数
     */
    public Integer deleteJobLevelById(Integer id) {
        // 调用 JobLevelMapper 删除指定 ID 的职位等级
        return jobLevelMapper.deleteByPrimaryKey(id);
    }

    /**
     * 删除多个职位等级
     *
     * @param ids 要删除的职位等级 ID 数组
     * @return Integer 返回删除操作的结果，通常是影响的行数
     */
    public Integer deleteJobLevelsByIds(Integer[] ids) {
        // 调用 JobLevelMapper 批量删除职位等级
        return jobLevelMapper.deleteJobLevelsByIds(ids);
    }
}
