package org.javaboy.vhr.controller.system.basic;

import org.javaboy.vhr.model.Department;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理控制器
 * 负责部门的增删改查操作
 *
 * @作者 江南一点雨
 * @时间 2019-10-21
 */
@RestController
@RequestMapping("/system/basic/department") // 定义统一请求路径前缀
public class DepartmentController {
    @Autowired
    DepartmentService departmentService; // 注入部门业务逻辑层

    /**
     * 获取所有部门（树形结构）
     * GET /system/basic/department/
     * @return List<Department>
     */
    @GetMapping("/")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    /**
     * 添加新部门
     * POST /system/basic/department/
     * @param dep 前端传递的部门对象（JSON 格式）
     * @return RespBean 返回操作结果和新建的部门对象
     */
    @PostMapping("/")
    public RespBean addDep(@RequestBody Department dep) {
        // 调用 service 添加部门，执行结果会写入 dep.result
        departmentService.addDep(dep);
        if (dep.getResult() == 1) {
            return RespBean.ok("添加成功", dep);
        }
        return RespBean.error("添加失败");
    }

    /**
     * 根据部门 ID 删除部门
     * DELETE /system/basic/department/{id}
     * @param id 部门 ID
     * @return RespBean 返回删除结果
     */
    @DeleteMapping("/{id}")
    public RespBean deleteDepById(@PathVariable Integer id) {
        Department dep = new Department();
        dep.setId(id); // 传入部门 ID
        departmentService.deleteDepById(dep); // 执行删除操作，结果写入 dep.result

        // 根据 result 值判断删除情况
        if (dep.getResult() == -2) {
            return RespBean.error("该部门下有子部门，删除失败");
        } else if (dep.getResult() == -1) {
            return RespBean.error("该部门下有员工，删除失败");
        } else if (dep.getResult() == 1) {
            return RespBean.ok("删除成功");
        }
        return RespBean.error("删除失败");
    }
}
