package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.HrMapper;
import org.javaboy.vhr.mapper.HrRoleMapper;
import org.javaboy.vhr.model.Hr;
import org.javaboy.vhr.utils.HrUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * HrService 负责处理 HR 用户的认证、权限管理、以及其他与 HR 相关的操作
 * <p>
 * 主要用于集成 Spring Security，提供用户认证服务，并提供 HR 用户管理相关的方法。
 * </p>
 */
@Service // 将此类标注为 Spring 的服务类，自动被 Spring 容器管理
public class HrService implements UserDetailsService {

    @Autowired
    HrMapper hrMapper; // HR 数据访问接口

    @Autowired
    HrRoleMapper hrRoleMapper; // HR 角色数据访问接口

    /**
     * 根据用户名加载用户信息
     * <p>
     * 重写 Spring Security 的 UserDetailsService 接口，提供根据用户名查询用户信息的方法。
     * </p>
     *
     * @param username 用户名
     * @return 返回符合条件的 UserDetails 用户信息
     * @throws UsernameNotFoundException 如果用户名不存在，抛出此异常
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Hr hr = hrMapper.loadUserByUsername(username); // 从数据库获取 HR 用户信息
        if (hr == null) {
            throw new UsernameNotFoundException("用户名不存在!"); // 用户名不存在，抛出异常
        }
        hr.setRoles(hrMapper.getHrRolesById(hr.getId())); // 获取该用户的角色信息
        return hr; // 返回用户详情
    }

    /**
     * 获取所有 HR 用户
     * <p>
     * 根据关键字获取所有 HR 用户信息。
     * </p>
     *
     * @param keywords 关键字
     * @return 返回 HR 用户列表
     */
    public List<Hr> getAllHrs(String keywords) {
        return hrMapper.getAllHrs(HrUtils.getCurrentHr().getId(), keywords); // 获取当前 HR 用户及其搜索关键字匹配的用户
    }

    /**
     * 更新 HR 用户信息
     *
     * @param hr HR 用户对象
     * @return 返回更新的记录数
     */
    public Integer updateHr(Hr hr) {
        return hrMapper.updateByPrimaryKeySelective(hr); // 更新用户信息（仅更新有变动的字段）
    }

    /**
     * 更新 HR 用户角色
     * <p>
     * 删除旧的角色，添加新的角色，并确保操作的事务完整性。
     * </p>
     *
     * @param hrid HR 用户 ID
     * @param rids 角色 ID 数组
     * @return 如果更新成功，返回 true；否则返回 false
     */
    @Transactional // 保证事务完整性
    public boolean updateHrRole(Integer hrid, Integer[] rids) {
        hrRoleMapper.deleteByHrid(hrid); // 删除原有角色
        return hrRoleMapper.addRole(hrid, rids) == rids.length; // 如果角色添加成功，返回 true
    }

    /**
     * 根据 HR 用户 ID 删除 HR 用户
     *
     * @param id HR 用户 ID
     * @return 返回删除的记录数
     */
    public Integer deleteHrById(Integer id) {
        return hrMapper.deleteByPrimaryKey(id); // 删除 HR 用户
    }

    /**
     * 获取当前 HR 用户之外的所有 HR 用户
     *
     * @return 返回当前 HR 用户之外的所有 HR 用户列表
     */
    public List<Hr> getAllHrsExceptCurrentHr() {
        return hrMapper.getAllHrsExceptCurrentHr(HrUtils.getCurrentHr().getId()); // 获取当前 HR 用户以外的所有用户
    }

    /**
     * 根据 HR 用户 ID 更新其个人信息
     *
     * @param hr HR 用户对象
     * @return 返回更新的记录数
     */
    public Integer updateHyById(Hr hr) {
        return hrMapper.updateByPrimaryKeySelective(hr); // 更新 HR 用户信息
    }

    /**
     * 更新 HR 用户密码
     * <p>
     * 验证原密码正确后，将新密码加密并更新数据库中的密码。
     * </p>
     *
     * @param oldpass 原密码
     * @param pass 新密码
     * @param hrid HR 用户 ID
     * @return 如果密码更新成功，返回 true；否则返回 false
     */
    public boolean updateHrPasswd(String oldpass, String pass, Integer hrid) {
        Hr hr = hrMapper.selectByPrimaryKey(hrid); // 获取 HR 用户信息
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(); // 创建密码加密对象
        if (encoder.matches(oldpass, hr.getPassword())) { // 验证原密码是否正确
            String encodePass = encoder.encode(pass); // 对新密码进行加密
            Integer result = hrMapper.updatePasswd(hrid, encodePass); // 更新密码
            if (result == 1) {
                return true; // 如果更新成功，返回 true
            }
        }
        return false; // 如果原密码不正确或更新失败，返回 false
    }

    /**
     * 更新 HR 用户头像
     *
     * @param url 头像 URL
     * @param id HR 用户 ID
     * @return 返回更新的记录数
     */
    public Integer updateUserface(String url, Integer id) {
        return hrMapper.updateUserface(url, id); // 更新 HR 用户头像
    }
}
