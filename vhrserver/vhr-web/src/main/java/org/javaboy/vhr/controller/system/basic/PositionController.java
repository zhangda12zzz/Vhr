package org.javaboy.vhr.controller.system.basic;

import org.javaboy.vhr.model.Position;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 职位管理控制器类
 * 处理职位相关的HTTP请求，包括增删改查操作
 *
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-10-01 15:52
 */
@RestController  // 标识这是一个REST控制器，自动将返回值转换为JSON格式
@RequestMapping("/system/basic/pos")  // 设置控制器的基础请求路径
public class PositionController {

    /**
     * 注入职位服务类，用于处理业务逻辑
     */
    @Autowired
    PositionService positionService;

    /**
     * 获取所有职位信息
     * 处理GET请求：/system/basic/pos/
     *
     * @return List<Position> 职位列表
     */
    @GetMapping("/")
    public List<Position> getAllPositions() {
        // 调用服务层方法获取所有职位数据
        return positionService.getAllPositions();
    }

    /**
     * 添加新职位
     * 处理POST请求：/system/basic/pos/
     *
     * @param position 要添加的职位对象，通过@RequestBody从请求体中获取JSON数据并自动转换
     * @return RespBean 统一响应对象，包含操作结果信息
     */
    @PostMapping("/")
    public RespBean addPosition(@RequestBody Position position) {
        // 调用服务层方法添加职位，判断受影响行数是否为1
        if (positionService.addPosition(position) == 1) {
            // 添加成功，返回成功响应
            return RespBean.ok("添加成功!");
        }
        // 添加失败，返回错误响应
        return RespBean.error("添加失败!");
    }

    /**
     * 更新职位信息
     * 处理PUT请求：/system/basic/pos/
     *
     * @param position 要更新的职位对象，包含完整的职位信息
     * @return RespBean 统一响应对象，包含操作结果信息
     */
    @PutMapping("/")
    public RespBean updatePositions(@RequestBody Position position) {
        // 调用服务层方法更新职位，判断受影响行数是否为1
        if (positionService.updatePositions(position) == 1) {
            // 更新成功，返回成功响应
            return RespBean.ok("更新成功!");
        }
        // 更新失败，返回错误响应
        return RespBean.error("更新失败!");
    }

    /**
     * 根据ID删除单个职位
     * 处理DELETE请求：/system/basic/pos/{id}
     *
     * @param id 要删除的职位ID，通过@PathVariable从URL路径中获取
     * @return RespBean 统一响应对象，包含操作结果信息
     */
    @DeleteMapping("/{id}")
    public RespBean deletePositionById(@PathVariable Integer id) {
        // 调用服务层方法删除指定ID的职位，判断受影响行数是否为1
        if (positionService.deletePositionById(id) == 1) {
            // 删除成功，返回成功响应
            return RespBean.ok("删除成功!");
        }
        // 删除失败，返回错误响应
        return RespBean.error("删除失败!");
    }

    /**
     * 批量删除职位
     * 处理DELETE请求：/system/basic/pos/
     *
     * @param ids 要删除的职位ID数组，通过请求参数传递
     * @return RespBean 统一响应对象，包含操作结果信息
     */
    @DeleteMapping("/")
    public RespBean deletePositionsByIds(Integer[] ids) {
        // 调用服务层方法批量删除职位，判断实际删除的数量是否等于传入的ID数量
        if (positionService.deletePositionsByIds(ids) == ids.length) {
            // 全部删除成功，返回成功响应
            return RespBean.ok("删除成功!");
        }
        // 部分或全部删除失败，返回错误响应
        return RespBean.error("删除失败!");
    }
}
