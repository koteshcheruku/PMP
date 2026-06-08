package com.project.PmpManagement1.model;

import lombok.Getter;

@Getter
public enum Role {
    ADMIN("A"),
    INSTRUCTOR("I") ,
    USER("U");

    private final String code;

    Role(String code) {
        this.code = code;
    }

}
