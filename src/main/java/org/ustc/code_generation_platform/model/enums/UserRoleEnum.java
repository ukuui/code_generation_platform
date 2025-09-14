package org.ustc.code_generation_platform.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

import lombok.Getter; // Importing Getter annotation from Lombok for automatic generation of getter methods
/**
 * UserRoleEnum is an enumeration that represents different user roles in the system.
 * It provides a way to define user roles with their corresponding text representations and values.
 * The enum also includes a utility method to retrieve the enum instance based on its value.
 */
@Getter
public enum UserRoleEnum {

    /**
     * USER role with text "用户" and value "user"
     * Represents a regular user in the system
     */
    USER("用户", "user"),
    /**
     * ADMIN role with text "管理员" and value "admin"
     * Represents an administrator with elevated privileges
     */
    ADMIN("管理员", "admin");

    private final String text; // Stores the human-readable text representation of the role

    private final String value; // Stores the machine-readable value of the role

    /**
     * Constructor for UserRoleEnum
     * @param text The human-readable text representation of the role
     * @param value The machine-readable value of the role
     */
    UserRoleEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值的value
     * @return 枚举值
     */
    public static UserRoleEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (UserRoleEnum anEnum : UserRoleEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
