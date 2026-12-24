package com.example.accountservice.entity;

public enum AccountType {
    SAVINGS("S", "Savings"),
    CHECKING("C", "Checking");

    private final String code;
    private final String displayName;

    AccountType(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public String getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static AccountType fromCode(String code) {
        for (AccountType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unsupported account type: " + code);
    }
}