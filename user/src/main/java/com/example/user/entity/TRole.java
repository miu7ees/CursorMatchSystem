package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TRole {
    LECTURER("讲师"),
    ASSOCIATE_PROF("副教授"),
    PROFESSOR("教授");

    private final String label;

    TRole(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static TRole fromLabel(String label) {
        for (TRole role : TRole.values()) {
            if (role.label.equals(label)) {
                return role;
            }
        }
    throw new IllegalArgumentException("Invalid role: " + label);
    }
}
