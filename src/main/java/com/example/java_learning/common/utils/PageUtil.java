package com.example.java_learning.common.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page; // 使用 MyBatis Plus 的 Page
import com.example.java_learning.dto.request.PageRequest;

public class PageUtil {

    /**
     * 构建 MyBatis Plus 分页对象
     */
    public static <T> Page<T> buildPage(PageRequest request) {
        return new Page<>(request.getPage(), request.getPageSize());
    }

    /**
     * 构建 MyBatis Plus 分页对象（简化版）
     */
    public static <T> Page<T> buildPage(Integer page, Integer pageSize) {
        return new Page<>(page, pageSize);
    }
}