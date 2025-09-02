package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.SalaryMapper;
import org.javaboy.vhr.model.Salary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 薪资管理服务类
 * <p>
 * 提供薪资管理的业务逻辑，包括获取所有薪资记录、新增薪资记录、删除薪资记录和更新薪资记录。
 * </p>
 */
@Service
public class SalaryService {

    @Autowired
    SalaryMapper salaryMapper; // 薪资数据访问对象，用于与数据库交互

    /**
     * 获取所有薪资记录
     * <p>
     * 获取系统中所有员工的薪资记录。
     * </p>
     *
     * @return 所有薪资记录的列表
     */
    public List<Salary> getAllSalaries() {
        return salaryMapper.getAllSalaries(); // 调用数据层方法获取所有薪资记录
    }

    /**
     * 添加新的薪资记录
     * <p>
     * 在添加薪资记录时，会自动设置当前的创建时间（即 `createDate` 字段）。
     * </p>
     *
     * @param salary 薪资对象，包含员工的薪资信息
     * @return 插入操作的返回结果，通常是插入成功后的行数
     */
    public Integer addSalary(Salary salary) {
        salary.setCreateDate(new Date()); // 设置薪资记录的创建日期
        return salaryMapper.insertSelective(salary); // 调用数据层方法插入新的薪资记录
    }

    /**
     * 根据薪资记录 ID 删除薪资记录
     * <p>
     * 根据传入的 ID 删除指定的薪资记录。
     * </p>
     *
     * @param id 薪资记录的 ID
     * @return 删除操作的返回结果，通常是删除成功后的行数
     */
    public Integer deleteSalaryById(Integer id) {
        return salaryMapper.deleteByPrimaryKey(id); // 调用数据层方法删除指定的薪资记录
    }

    /**
     * 根据薪资记录 ID 更新薪资信息
     * <p>
     * 更新薪资记录的部分信息，根据传入的 `Salary` 对象进行更新。
     * </p>
     *
     * @param salary 更新的薪资对象
     * @return 更新操作的返回结果，通常是更新成功后的行数
     */
    public Integer updateSalaryById(Salary salary) {
        return salaryMapper.updateByPrimaryKeySelective(salary); // 调用数据层方法更新薪资记录
    }
}
