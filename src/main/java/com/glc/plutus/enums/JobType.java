package com.glc.plutus.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum JobType {
    TEACHING_FOCUSED(1, "教学为主型"),
    RESEARCH_FOCUSED(2, "科研为主型"),
    BALANCED(3, "教学科研并重型");

    private final Integer code;

    @JsonValue
    private final String description;

    public static JobType fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (JobType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}