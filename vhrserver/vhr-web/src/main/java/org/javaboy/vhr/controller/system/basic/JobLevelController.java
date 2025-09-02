package org.javaboy.vhr.controller.system.basic;

import org.javaboy.vhr.model.JobLevel;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.JobLevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-01 17:59
 *
 * 职称等级管理控制器，处理职称等级的CRUD操作
 * 基础数据管理模块中的职称等级管理功能
 */
@RestController // 声明为REST控制器，返回JSON数据
@RequestMapping("/system/basic/joblevel") // 定义基础路径
public class JobLevelController {

    @Autowired
    JobLevelService jobLevelService; // 注入职称等级服务层

    /**
     * 获取所有职称等级信息
     * GET请求：/system/basic/joblevel/
     * @return 返回所有职称等级的列表
     */
    @GetMapping("/")
    public List<JobLevel> getAllJobLevels() {
        return jobLevelService.getAllJobLevels();
    }

    /**
     * 添加新的职称等级
     * POST请求：/system/basic/joblevel/
     * @param jobLevel 通过请求体传递的职称等级对象
     * @return 操作结果响应对象
     */
    @PostMapping("/")
    public RespBean addJobLevel(@RequestBody JobLevel jobLevel) {
        if (jobLevelService.addJobLevel(jobLevel) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    /**
     * 根据ID更新职称等级信息
     * PUT请求：/system/basic/joblevel/
     * @param jobLevel 通过请求体传递的职称等级对象（包含ID）
     * @return 操作结果响应对象
     */
    @PutMapping("/")
    public RespBean updateJobLevelById(@RequestBody JobLevel jobLevel) {
        if (jobLevelService.updateJobLevelById(jobLevel) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 根据ID删除单个职称等级
     * DELETE请求：/system/basic/joblevel/{id}
     * @param id 路径变量，要删除的职称等级ID
     * @return 操作结果响应对象
     */
    @DeleteMapping("/{id}")
    public RespBean deleteJobLevelById(@PathVariable Integer id) {
        if (jobLevelService.deleteJobLevelById(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }

    /**
     * 批量删除职称等级
     * DELETE请求：/system/basic/joblevel/?ids=1,2,3
     * @param ids 要删除的职称等级ID数组
     * @return 操作结果响应对象
     */
    @DeleteMapping("/")
    public RespBean deleteJobLevelsByIds(Integer[] ids) {
        if (jobLevelService.deleteJobLevelsByIds(ids) == ids.length) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }
}