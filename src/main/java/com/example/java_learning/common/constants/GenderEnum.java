package com.example.java_learning.common.constants;

import com.baomidou.mybatisplus.annotation.IEnum;
import lombok.Getter;

@Getter
public enum GenderEnum implements IEnum<Integer> {
    UNKNOWN(0, "未知"),
    MALE(1, "男"),
    FEMALE(2, "女");

    private final Integer value;
    private final String desc;

    GenderEnum(Integer value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    @Override
    public Integer getValue() {
        return this.value;
    }

    public static GenderEnum getByValue(Integer value) {
        for (GenderEnum gender : values()) {
            if (gender.getValue().equals(value)) {
                return gender;
            }
        }
        return UNKNOWN;
    }

    public static GenderEnum getByDesc(String desc) {
        for (GenderEnum gender : values()) {
            if (gender.getDesc().equals(desc)) {
                return gender;
            }
        }
        return UNKNOWN;
    }
}