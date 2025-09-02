package org.javaboy.vhr.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class Hr implements UserDetails {

    // 用户 ID
    private Integer id;

    // 用户姓名
    private String name;

    // 用户手机号码
    private String phone;

    // 用户座机号码
    private String telephone;

    // 用户地址
    private String address;

    // 用户是否启用
    private Boolean enabled;

    // 用户登录用户名
    private String username;

    // 用户密码
    private String password;

    // 用户头像
    private String userface;

    // 用户备注
    private String remark;

    // 用户角色列表
    private List<Role> roles;

    // 重写 equals 方法，判断两个 Hr 对象是否相同，依据是 username 字段
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // 如果是同一个对象，直接返回 true
        if (o == null || getClass() != o.getClass()) return false; // 如果对象为空或者类型不同，返回 false
        Hr hr = (Hr) o; // 强制转换为 Hr 类型
        return Objects.equals(username, hr.username); // 判断用户名是否相等
    }

    // 重写 hashCode 方法，使用 username 字段生成哈希值
    @Override
    public int hashCode() {
        return Objects.hash(username); // 根据 username 字段生成 hash code
    }

    // 获取用户的角色列表
    public List<Role> getRoles() {
        return roles;
    }

    // 设置用户的角色列表
    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    // 获取用户 ID
    public Integer getId() {
        return id;
    }

    // 设置用户 ID
    public void setId(Integer id) {
        this.id = id;
    }

    // 获取用户姓名
    public String getName() {
        return name;
    }

    // 设置用户姓名
    public void setName(String name) {
        this.name = name == null ? null : name.trim(); // 去除首尾空格
    }

    // 获取用户手机号码
    public String getPhone() {
        return phone;
    }

    // 设置用户手机号码
    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim(); // 去除首尾空格
    }

    // 获取用户座机号码
    public String getTelephone() {
        return telephone;
    }

    // 设置用户座机号码
    public void setTelephone(String telephone) {
        this.telephone = telephone == null ? null : telephone.trim(); // 去除首尾空格
    }

    // 获取用户地址
    public String getAddress() {
        return address;
    }

    // 设置用户地址
    public void setAddress(String address) {
        this.address = address == null ? null : address.trim(); // 去除首尾空格
    }

    // 设置用户是否启用
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    // 获取用户名
    public String getUsername() {
        return username;
    }

    // 实现 UserDetails 接口的 isAccountNonExpired 方法，表示账户是否过期
    @Override
    public boolean isAccountNonExpired() {
        return true; // 账户不会过期
    }

    // 实现 UserDetails 接口的 isAccountNonLocked 方法，表示账户是否被锁定
    @Override
    public boolean isAccountNonLocked() {
        return true; // 账户不会被锁定
    }

    // 实现 UserDetails 接口的 isCredentialsNonExpired 方法，表示凭证（密码）是否过期
    @Override
    public boolean isCredentialsNonExpired() {
        return true; // 凭证不会过期
    }

    // 实现 UserDetails 接口的 isEnabled 方法，表示账户是否启用
    @Override
    public boolean isEnabled() {
        return enabled; // 根据 enabled 字段决定账户是否启用
    }

    // 设置用户名
    public void setUsername(String username) {
        this.username = username == null ? null : username.trim(); // 去除首尾空格
    }

    // 实现 UserDetails 接口的 getAuthorities 方法，返回用户的权限（角色）
    @Override
    @JsonIgnore // 该字段不序列化为 JSON
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>(roles.size()); // 创建一个权限列表
        for (Role role : roles) {
            authorities.add(new SimpleGrantedAuthority(role.getName())); // 将每个角色转换为权限
        }
        return authorities; // 返回权限列表
    }

    // 获取用户密码
    public String getPassword() {
        return password;
    }

    // 设置用户密码
    public void setPassword(String password) {
        this.password = password == null ? null : password.trim(); // 去除首尾空格
    }

    // 获取用户头像
    public String getUserface() {
        return userface;
    }

    // 设置用户头像
    public void setUserface(String userface) {
        this.userface = userface == null ? null : userface.trim(); // 去除首尾空格
    }

    // 获取用户备注
    public String getRemark() {
        return remark;
    }

    // 设置用户备注
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim(); // 去除首尾空格
    }
}
