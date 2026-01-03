package com.example.java_learning.dto.response;

import com.example.java_learning.common.constants.ResultCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "API统一响应格式")
public class ApiResponse<T> {

    @Schema(description = "状态码", example = "200")
    private Integer code;

    @Schema(description = "响应消息", example = "操作成功")
    private String message;

    @Schema(description = "响应数据")
    private T data;

    @Schema(description = "分页信息")
    private PageInfo page;

    // 用于分页响应的静态方法
    public static <T> ApiResponse<T> success(T data, PageInfo page) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(ResultCode.SUCCESS.getCode());
        response.setMessage(ResultCode.SUCCESS.getMessage());
        response.setData(data);
        response.setPage(page);
        return response;
    }

    // 用于非分页响应的静态方法
    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(ResultCode.SUCCESS.getCode());
        response.setMessage(ResultCode.SUCCESS.getMessage());
        response.setData(data);
        return response;
    }

    // 错误响应
    public static <T> ApiResponse<T> error(Integer code, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(code);
        response.setMessage(message);
        return response;
    }

    public static <T> ApiResponse<T> error(ResultCode resultCode) {
        return error(resultCode.getCode(), resultCode.getMessage());
    }

    @Data
    @Schema(description = "分页信息")
    public static class PageInfo {

        @Schema(description = "当前页码")
        private Integer page;

        @Schema(description = "每页大小")
        private Integer pageSize;

        @Schema(description = "总记录数")
        private Long total;

        @Schema(description = "总页数")
        private Integer totalPages;

        public PageInfo(Integer page, Integer pageSize, Long total, Integer totalPages) {
            this.page = page;
            this.pageSize = pageSize;
            this.total = total;
            this.totalPages = totalPages;
        }
    }
}