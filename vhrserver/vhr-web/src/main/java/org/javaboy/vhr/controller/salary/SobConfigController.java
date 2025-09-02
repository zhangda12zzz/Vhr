package org.javaboy.vhr.controller.salary;

import org.javaboy.vhr.model.Employee;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.model.RespPageBean;
import org.javaboy.vhr.model.Salary;
import org.javaboy.vhr.service.EmployeeService;
import org.javaboy.vhr.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 薪资配置控制器
 * 主要负责员工与工资账套的绑定、更新和查询操作
 */
@RestController
@RequestMapping("/salary/sobcfg")
public class SobConfigController {
    @Autowired
    EmployeeService employeeService; // 员工业务逻辑层
    @Autowired
    SalaryService salaryService;     // 工资账套业务逻辑层

    /**
     * 分页查询员工及其绑定的工资账套信息
     * @param page 页码（默认为1）
     * @param size 每页大小（默认为10）
     * @return RespPageBean 包含分页的员工与工资账套信息
     */
    @GetMapping("/")
    public RespPageBean getEmployeeByPageWithSalary(@RequestParam(defaultValue = "1") Integer page,
                                                    @RequestParam(defaultValue = "10") Integer size) {
        return employeeService.getEmployeeByPageWithSalary(page, size);
    }

    /**
     * 获取所有工资账套
     * @return 工资账套列表
     */
    @GetMapping("/salaries")
    public List<Salary> getAllSalaries() {
        return salaryService.getAllSalaries();
    }

    /**
     * 更新指定员工的工资账套
     * @param eid 员工ID
     * @param sid 工资账套ID
     * @return 操作结果 RespBean（成功或失败提示）
     */
    @PutMapping("/")
    public RespBean updateEmployeeSalaryById(Integer eid, Integer sid) {
        Integer result = employeeService.updateEmployeeSalaryById(eid, sid);
        if (result == 1 || result == 2) {
            return RespBean.ok("更新成功");
        }
        return RespBean.error("更新失败");
    }
}
