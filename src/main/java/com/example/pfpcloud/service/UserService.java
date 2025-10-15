package com.example.pfpcloud.service;

import com.example.pfpcloud.pojo.entity.User;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);

    /**
     * 根据ID查询用户
     */
    User getById(Long id);

    /**
     * 更新用户
     */
    void updateById(User user);

}
