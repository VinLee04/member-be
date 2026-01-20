package com.demo.app.type;

public enum DirNameEnum {
    USER_AVATAR("user-avatar"),
    APP_TOOL_LOGO("app-tool"),
    ;

    private final String value;

    DirNameEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
