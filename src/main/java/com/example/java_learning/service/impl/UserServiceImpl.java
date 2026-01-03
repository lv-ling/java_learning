package com.example.java_learning.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page; // 确保使用 MyBatis Plus 的 Page
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.java_learning.common.utils.PageUtil;
import com.example.java_learning.dto.request.UserQueryRequest;
import com.example.java_learning.dto.response.PageResult;
import com.example.java_learning.dto.response.UserResponse;
import com.example.java_learning.entity.User;
import com.example.java_learning.mapper.UserMapper;
import com.example.java_learning.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public PageResult<UserResponse> queryUserPage(UserQueryRequest request) {
        // 构建查询条件
        LambdaQueryWrapper<User> wrapper = buildQueryWrapper(request);

        // 执行分页查询 - 使用 MyBatis Plus 的 Page
        Page<User> page = PageUtil.buildPage(request);
        Page<User> userPage = baseMapper.selectPage(page, wrapper);

        // 转换为响应对象
        List<UserResponse> userResponses = userPage.getRecords().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return new PageResult<>(
                (int) userPage.getCurrent(),
                (int) userPage.getSize(),
                userPage.getTotal(),
                userResponses
        );
    }

    @Override
    public List<UserResponse> queryUserList(UserQueryRequest request) {
        LambdaQueryWrapper<User> wrapper = buildQueryWrapper(request);
        List<User> users = baseMapper.selectList(wrapper);
        return users.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private LambdaQueryWrapper<User> buildQueryWrapper(UserQueryRequest request) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();

//        wrapper.eq(User::getDeleted, 0);

        if (request.getId() != null) {
            wrapper.eq(User::getId, request.getId());
        }
        if (request.getUserName() != null && !request.getUserName().isEmpty()) {
            wrapper.like(User::getUserName, request.getUserName());
        }
        if (request.getAge() != null) {
            wrapper.eq(User::getAge, request.getAge());
        }
        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            wrapper.like(User::getEmail, request.getEmail());
        }
        if (request.getGender() != null) {
            wrapper.eq(User::getGender, request.getGender());
        }
        if (request.getPhone() != null && !request.getPhone().isEmpty()) {
            wrapper.like(User::getPhone, request.getPhone());
        }

//        // 排序
//        if (request.getOrderBy() != null && !request.getOrderBy().isEmpty()) {
//            boolean isAsc = "asc".equalsIgnoreCase(request.getOrderDirection());
//            wrapper.orderBy(true, isAsc, parseOrderBy(request.getOrderBy()));
//        } else {
//            wrapper.orderByDesc("create_time"); // 使用字符串列名
//        }

        return wrapper;
    }

    private String parseOrderBy(String orderBy) {
        // 字段映射逻辑
        // 例如：如果前端传 "createTime"，但数据库字段是 "create_time"，可以在这里转换
        switch (orderBy) {
            case "createTime": return "create_time";
            case "updateTime": return "update_time";
            case "userName": return "user_name";
            default: return orderBy;
        }
    }

    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtil.copyProperties(user, response);
        // 获取gender的值
        if (user.getGender() != null) {
            response.setGenderCode(user.getGender().getValue());
            // 注意：UserResponse中的setGenderCode方法已经设置了gender字段
        }
        return response;
    }
}