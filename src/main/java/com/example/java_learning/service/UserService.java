package com.example.java_learning.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.java_learning.dto.request.UserQueryRequest;
import com.example.java_learning.dto.response.PageResult;
import com.example.java_learning.dto.response.UserResponse;
import com.example.java_learning.entity.User;

import java.util.List;

public interface UserService extends IService<User> {

    /**
     * 分页查询用户列表
     */
    PageResult<UserResponse> queryUserPage(UserQueryRequest request);

    /**
     * 根据条件查询用户列表
     */
    List<UserResponse> queryUserList(UserQueryRequest request);
}