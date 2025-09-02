package org.javaboy.vhr.controller.emp;

import org.javaboy.vhr.model.*;
import org.javaboy.vhr.service.*;
import org.javaboy.vhr.utils.POIUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;

/**
 * 员工基础信息控制器
 * 主要负责员工的增删改查、导入导出等功能
 */
@RestController
@RequestMapping("/employee/basic") // 请求路径前缀，例如：http://localhost:8080/employee/basic
public class EmpBasicController {
    @Autowired
    EmployeeService employeeService;
    @Autowired
    NationService nationService;
    @Autowired
    PoliticsstatusService politicsstatusService;
    @Autowired
    JobLevelService jobLevelService;
    @Autowired
    PositionService positionService;
    @Autowired
    DepartmentService departmentService;

    /**
     * 分页查询员工信息，可带条件查询
     * 请求方式：GET
     * 路径：/employee/basic/
     * @param page 页码（默认为1）
     * @param size 每页数量（默认为10）
     * @param employee 查询条件封装的员工对象
     * @param beginDateScope 入职日期范围
     * @return 分页结果，包含员工数据列表和总条数
     */
    @GetMapping("/")
    public RespPageBean getEmployeeByPage(@RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size,
                                          Employee employee,
                                          Date[] beginDateScope) {
        return employeeService.getEmployeeByPage(page, size, employee, beginDateScope);
    }

    /**
     * 添加新员工
     * 请求方式：POST
     * 路径：/employee/basic/
     * @param employee 前端传递的员工信息
     * @return 操作结果提示
     */
    @PostMapping("/")
    public RespBean addEmp(@RequestBody Employee employee) {
        if (employeeService.addEmp(employee) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    /**
     * 根据员工ID删除员工
     * 请求方式：DELETE
     * 路径：/employee/basic/{id}
     * @param id 员工ID
     * @return 操作结果提示
     */
    @DeleteMapping("/{id}")
    public RespBean deleteEmpByEid(@PathVariable Integer id) {
        if (employeeService.deleteEmpByEid(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }

    /**
     * 更新员工信息
     * 请求方式：PUT
     * 路径：/employee/basic/
     * @param employee 员工信息对象
     * @return 操作结果提示
     */
    @PutMapping("/")
    public RespBean updateEmp(@RequestBody Employee employee) {
        if (employeeService.updateEmp(employee) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    /**
     * 获取所有民族信息
     * 请求方式：GET
     * 路径：/employee/basic/nations
     * @return 民族列表
     */
    @GetMapping("/nations")
    public List<Nation> getAllNations() {
        return nationService.getAllNations();
    }

    /**
     * 获取所有政治面貌信息
     * 请求方式：GET
     * 路径：/employee/basic/politicsstatus
     * @return 政治面貌列表
     */
    @GetMapping("/politicsstatus")
    public List<Politicsstatus> getAllPoliticsstatus() {
        return politicsstatusService.getAllPoliticsstatus();
    }

    /**
     * 获取所有职称等级
     * 请求方式：GET
     * 路径：/employee/basic/joblevels
     * @return 职称等级列表
     */
    @GetMapping("/joblevels")
    public List<JobLevel> getAllJobLevels() {
        return jobLevelService.getAllJobLevels();
    }

    /**
     * 获取所有职位信息
     * 请求方式：GET
     * 路径：/employee/basic/positions
     * @return 职位列表
     */
    @GetMapping("/positions")
    public List<Position> getAllPositions() {
        return positionService.getAllPositions();
    }

    /**
     * 获取下一个工号
     * 请求方式：GET
     * 路径：/employee/basic/maxWorkID
     * @return 下一个可用工号，格式化为8位数字
     */
    @GetMapping("/maxWorkID")
    public RespBean maxWorkID() {
        RespBean respBean = RespBean.build().setStatus(200)
                .setObj(String.format("%08d", employeeService.maxWorkID() + 1));
        return respBean;
    }

    /**
     * 获取所有部门信息
     * 请求方式：GET
     * 路径：/employee/basic/deps
     * @return 部门列表
     */
    @GetMapping("/deps")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    /**
     * 导出员工数据为Excel文件
     * 请求方式：GET
     * 路径：/employee/basic/export
     * @return Excel文件（二进制数据）
     */
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportData() {
        // 查询所有员工数据
        List<Employee> list = (List<Employee>) employeeService
                .getEmployeeByPage(null, null, new Employee(), null)
                .getData();
        // 调用工具类生成Excel并返回文件流
        return POIUtils.employee2Excel(list);
    }

    /**
     * 从Excel文件导入员工数据
     * 请求方式：POST
     * 路径：/employee/basic/import
     * @param file 上传的Excel文件
     * @return 操作结果提示
     * @throws IOException 文件读取异常
     */
    @PostMapping("/import")
    public RespBean importData(MultipartFile file) throws IOException {
        // 从Excel中解析员工数据，映射相关的基础信息
        List<Employee> list = POIUtils.excel2Employee(
                file,
                nationService.getAllNations(),
                politicsstatusService.getAllPoliticsstatus(),
                departmentService.getAllDepartmentsWithOutChildren(),
                positionService.getAllPositions(),
                jobLevelService.getAllJobLevels()
        );
        // 批量插入数据库
        if (employeeService.addEmps(list) == list.size()) {
            return RespBean.ok("上传成功");
        }
        return RespBean.error("上传失败");
    }
}
