package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.PositionMapper;
import org.javaboy.vhr.model.Position;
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
 * @时间 2019-10-01 15:54
 *
 * PositionService —— 职位管理的服务层
 * 主要负责职位的增删改查业务逻辑
 */
@Service   // 标记为 Spring 的服务组件
public class PositionService {

    @Autowired
    PositionMapper positionMapper;   // 注入 MyBatis Mapper，用于操作数据库

    /**
     * 查询所有职位
     * @return 职位列表
     */
    public List<Position> getAllPositions() {
        return positionMapper.getAllPositions();
    }

    /**
     * 添加职位
     * @param position 新职位对象
     * @return 受影响的行数（1表示添加成功）
     */
    public Integer addPosition(Position position) {
        // 新增职位时默认启用
        position.setEnabled(true);
        // 设置创建时间
        position.setCreateDate(new Date());
        // 使用 insertSelective：只插入非空字段
        return positionMapper.insertSelective(position);
    }

    /**
     * 更新职位
     * @param position 要更新的职位对象
     * @return 受影响的行数（1表示更新成功）
     */
    public Integer updatePositions(Position position) {
        return positionMapper.updateByPrimaryKeySelective(position);
    }

    /**
     * 根据 ID 删除职位
     * @param id 职位 ID
     * @return 受影响的行数（1表示删除成功）
     */
    public Integer deletePositionById(Integer id) {
        return positionMapper.deleteByPrimaryKey(id);
    }

    /**
     * 批量删除职位
     * @param ids 职位 ID 数组
     * @return 受影响的行数（删除的数量）
     */
    public Integer deletePositionsByIds(Integer[] ids) {
        return positionMapper.deletePositionsByIds(ids);
    }
}
