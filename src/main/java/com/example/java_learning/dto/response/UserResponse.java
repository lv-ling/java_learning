package com.example.java_learning.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "用户响应数据")
public class UserResponse {

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "性别")
    private String gender;

    @Schema(description = "性别编码")
    private Integer genderCode;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    public void setGenderCode(Integer genderCode) {
        this.genderCode = genderCode;
        this.gender = com.example.java_learning.common.constants.GenderEnum
                .getByValue(genderCode)
                .getDesc();
    }
}