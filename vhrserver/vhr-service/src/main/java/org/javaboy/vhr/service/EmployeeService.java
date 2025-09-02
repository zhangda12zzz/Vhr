package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.EmployeeMapper;
import org.javaboy.vhr.model.Employee;
import org.javaboy.vhr.model.MailConstants;
import org.javaboy.vhr.model.MailSendLog;
import org.javaboy.vhr.model.RespPageBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 员工服务类
 * 负责员工信息的管理，包括分页查询、添加员工、删除员工等。
 * 还涉及邮件发送和消息队列的操作，用于异步发送邮件通知。
 */
@Service
public class EmployeeService {

    // 注入员工信息操作的 Mapper
    @Autowired
    EmployeeMapper employeeMapper;

    // 注入 RabbitMQ 模板，用于发送消息
    @Autowired
    RabbitTemplate rabbitTemplate;

    // 注入邮件发送日志服务，用于记录发送的邮件信息
    @Autowired
    MailSendLogService mailSendLogService;

    // 创建日志记录器
    public final static Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    // 用于格式化日期
    SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");
    SimpleDateFormat monthFormat = new SimpleDateFormat("MM");

    // 用于格式化合同期限（精确到两位小数）
    DecimalFormat decimalFormat = new DecimalFormat("##.00");

    /**
     * 分页查询员工信息
     *
     * @param page 当前页数
     * @param size 每页显示条数
     * @param employee 查询条件
     * @param beginDateScope 起始日期范围
     * @return 返回封装的分页数据（RespPageBean）
     */
    public RespPageBean getEmployeeByPage(Integer page, Integer size, Employee employee, Date[] beginDateScope) {
        if (page != null && size != null) {
            page = (page - 1) * size;
        }
        List<Employee> data = employeeMapper.getEmployeeByPage(page, size, employee, beginDateScope);
        Long total = employeeMapper.getTotal(employee, beginDateScope);
        RespPageBean bean = new RespPageBean();
        bean.setData(data);  // 设置员工数据
        bean.setTotal(total); // 设置数据总条数
        return bean;
    }

    /**
     * 添加员工信息
     *
     * @param employee 员工信息
     * @return 返回操作结果（成功返回1，失败返回0）
     */
    public Integer addEmp(Employee employee) {
        // 计算合同期限（月数）
        Date beginContract = employee.getBeginContract();
        Date endContract = employee.getEndContract();
        double month = (Double.parseDouble(yearFormat.format(endContract)) - Double.parseDouble(yearFormat.format(beginContract))) * 12
                + (Double.parseDouble(monthFormat.format(endContract)) - Double.parseDouble(monthFormat.format(beginContract)));
        employee.setContractTerm(Double.parseDouble(decimalFormat.format(month / 12))); // 设置员工的合同年限

        // 保存员工信息
        int result = employeeMapper.insertSelective(employee);

        // 如果员工添加成功，发送邮件通知
        if (result == 1) {
            Employee emp = employeeMapper.getEmployeeById(employee.getId());

            // 生成消息的唯一ID
            String msgId = UUID.randomUUID().toString();
            MailSendLog mailSendLog = new MailSendLog();
            mailSendLog.setMsgId(msgId);  // 设置消息ID
            mailSendLog.setCreateTime(new Date());  // 设置创建时间
            mailSendLog.setExchange(MailConstants.MAIL_EXCHANGE_NAME);  // 设置交换机名称
            mailSendLog.setRouteKey(MailConstants.MAIL_ROUTING_KEY_NAME);  // 设置路由键
            mailSendLog.setEmpId(emp.getId());  // 设置员工ID
            mailSendLog.setTryTime(new Date(System.currentTimeMillis() + 1000 * 60 * MailConstants.MSG_TIMEOUT));  // 设置超时重试时间
            mailSendLogService.insert(mailSendLog);  // 记录邮件发送日志

            // 发送消息到 RabbitMQ 队列
            rabbitTemplate.convertAndSend(MailConstants.MAIL_EXCHANGE_NAME, MailConstants.MAIL_ROUTING_KEY_NAME, emp, new CorrelationData(msgId));
        }

        return result;
    }

    /**
     * 获取最大工号（通常用于生成新的员工ID）
     *
     * @return 最大工号
     */
    public Integer maxWorkID() {
        return employeeMapper.maxWorkID();
    }

    /**
     * 根据员工ID删除员工
     *
     * @param id 员工ID
     * @return 返回操作结果（成功返回1，失败返回0）
     */
    public Integer deleteEmpByEid(Integer id) {
        return employeeMapper.deleteByPrimaryKey(id);
    }

    /**
     * 更新员工信息
     *
     * @param employee 员工信息
     * @return 返回操作结果（成功返回1，失败返回0）
     */
    public Integer updateEmp(Employee employee) {
        return employeeMapper.updateByPrimaryKeySelective(employee);
    }

    /**
     * 批量添加员工
     *
     * @param list 员工列表
     * @return 返回操作结果（成功返回影响的行数）
     */
    public Integer addEmps(List<Employee> list) {
        return employeeMapper.addEmps(list);
    }

    /**
     * 分页查询员工信息（包含薪资信息）
     *
     * @param page 当前页数
     * @param size 每页显示条数
     * @return 返回封装的分页数据（RespPageBean）
     */
    public RespPageBean getEmployeeByPageWithSalary(Integer page, Integer size) {
        if (page != null && size != null) {
            page = (page - 1) * size;
        }
        List<Employee> list = employeeMapper.getEmployeeByPageWithSalary(page, size);
        RespPageBean respPageBean = new RespPageBean();
        respPageBean.setData(list);  // 设置员工数据
        respPageBean.setTotal(employeeMapper.getTotal(null, null));  // 设置数据总条数
        return respPageBean;
    }

    /**
     * 更新员工薪资信息
     *
     * @param eid 员工ID
     * @param sid 薪资ID
     * @return 返回操作结果（成功返回1，失败返回0）
     */
    public Integer updateEmployeeSalaryById(Integer eid, Integer sid) {
        return employeeMapper.updateEmployeeSalaryById(eid, sid);
    }

    /**
     * 根据员工ID获取员工信息
     *
     * @param empId 员工ID
     * @return 返回员工信息
     */
    public Employee getEmployeeById(Integer empId) {
        return employeeMapper.getEmployeeById(empId);
    }
}
