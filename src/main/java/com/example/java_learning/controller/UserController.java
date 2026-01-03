package com.example.java_learning.controller;

import com.example.java_learning.dto.request.UserQueryRequest;
import com.example.java_learning.dto.response.ApiResponse;
import com.example.java_learning.dto.response.PageResult;
import com.example.java_learning.dto.response.UserResponse;
import com.example.java_learning.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Tag(name = "用户管理", description = "用户相关接口")
@Validated
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "分页查询用户列表 (POST)")
    @PostMapping("/queryPage")
    public ApiResponse<List<UserResponse>> queryUserPagePost(
            @Parameter(description = "查询参数")
            @RequestBody @Valid UserQueryRequest request) {

        PageResult<UserResponse> pageResult = userService.queryUserPage(request);

        ApiResponse.PageInfo pageInfo = new ApiResponse.PageInfo(
                pageResult.getPage(),
                pageResult.getPageSize(),
                pageResult.getTotal(),
                pageResult.getTotalPages()
        );

        // 使用 success 方法，传入数据列表和分页信息
        return ApiResponse.success(pageResult.getData(), pageInfo);
    }

    @Operation(summary = "查询用户列表 (POST)")
    @PostMapping("/queryList")
    public ApiResponse<List<UserResponse>> queryUserListPost(
            @Parameter(description = "查询参数")
            @RequestBody @Valid UserQueryRequest request) {

        List<UserResponse> userList = userService.queryUserList(request);
        return ApiResponse.success(userList);
    }
}