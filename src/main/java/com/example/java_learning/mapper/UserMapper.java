package com.example.java_learning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.java_learning.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("<script>" +
            "SELECT * FROM user " +
            "<where>" +
            "<if test='userName != null and userName != \"\"'> AND user_name LIKE CONCAT('%', #{userName}, '%') </if>" +
            "<if test='age != null'> AND age = #{age} </if>" +
            "<if test='email != null and email != \"\"'> AND email LIKE CONCAT('%', #{email}, '%') </if>" +
            "<if test='gender != null'> AND gender = #{gender} </if>" +
            "</where>" +
            "ORDER BY create_time DESC" +
            "</script>")
    List<User> selectByCondition(@Param("userName") String userName,
                                 @Param("age") Integer age,
                                 @Param("email") String email,
                                 @Param("gender") Integer gender);
}