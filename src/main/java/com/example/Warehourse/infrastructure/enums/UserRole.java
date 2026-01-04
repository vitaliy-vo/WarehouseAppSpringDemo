package com.example.Warehourse.infrastructure.enums;

public enum UserRole {
    ADMIN("administration"),
    INVENTORY_MANAGER_ONE("inventory_one"),
    INVENTORY_MANAGER_TWO("inventory_two");

    private final String code;


    UserRole(String code) {
        this.code = code;
    }


    public String getCode() {
        return code;
    }


    public static UserRole fromCode(String code) {
        for (UserRole role : UserRole.values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Неизвестная роль: " + code);
    }

}
