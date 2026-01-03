package com.example.java_learning.interceptor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;  // 修改这里
import jakarta.servlet.http.HttpServletResponse;  // 修改这里

@Slf4j
@Component
public class LogInterceptor implements HandlerInterceptor {

    private static final ThreadLocal<Long> startTime = new ThreadLocal<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        startTime.set(System.currentTimeMillis());

        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            log.info("请求开始: {} {}, 处理类: {}, 方法: {}",
                    request.getMethod(),
                    request.getRequestURI(),
                    handlerMethod.getBeanType().getSimpleName(),
                    handlerMethod.getMethod().getName());
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Long start = startTime.get();
        if (start != null) {
            long duration = System.currentTimeMillis() - start;
            log.info("请求结束: {} {}, 耗时: {}ms, 状态: {}",
                    request.getMethod(),
                    request.getRequestURI(),
                    duration,
                    response.getStatus());

            if (ex != null) {
                log.error("请求异常: {}", ex.getMessage(), ex);
            }

            startTime.remove();
        }
    }
}