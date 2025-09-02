package org.javaboy.vhr.controller.salary;

import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.model.Salary;
import org.javaboy.vhr.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 薪资管理控制器
 * 处理与薪资相关的增删改查请求
 */
@RestController
@RequestMapping("/salary/sob")  // 基础请求路径，例如：http://localhost:8080/salary/sob
public class SalaryController {
    @Autowired
    SalaryService salaryService; // 自动注入 SalaryService，用于处理业务逻辑

    /**
     * 获取所有薪资账套信息
     * 请求方式：GET
     * 请求路径：/salary/sob/
     * @return 返回所有薪资账套的列表
     */
    @GetMapping("/")
    public List<Salary> getAllSalaries() {
        return salaryService.getAllSalaries();
    }

    /**
     * 添加新的薪资账套
     * 请求方式：POST
     * 请求路径：/salary/sob/
     * @param salary 前端传递的薪资账套对象（JSON格式）
     * @return 返回操作结果（成功或失败的提示信息）
     */
    @PostMapping("/")
    public RespBean addSalary(@RequestBody Salary salary) {
        if (salaryService.addSalary(salary) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    /**
     * 根据ID删除薪资账套
     * 请求方式：DELETE
     * 请求路径：/salary/sob/{id}
     * @param id 薪资账套的ID
     * @return 返回删除操作的结果
     */
    @DeleteMapping("/{id}")
    public RespBean deleteSalaryById(@PathVariable Integer id) {
        if (salaryService.deleteSalaryById(id) == 1) {
            return RespBean.ok("删除成功！");
        }
        return RespBean.error("删除失败！");
    }

    /**
     * 根据ID更新薪资账套信息
     * 请求方式：PUT
     * 请求路径：/salary/sob/
     * @param salary 前端传递的薪资账套对象（JSON格式）
     * @return 返回更新操作的结果
     */
    @PutMapping("/")
    public RespBean updateSalaryById(@RequestBody Salary salary) {
        if (salaryService.updateSalaryById(salary) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }
}
