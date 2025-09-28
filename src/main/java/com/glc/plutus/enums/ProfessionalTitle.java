package com.glc.plutus.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProfessionalTitle {
    UNDEFINED(1, "未定级"),
    ASSISTANT(2, "助教"),
    LECTURER(3, "讲师"),
    ASSOCIATE_PROFESSOR(4, "副教授"),
    PROFESSOR(5, "教授");

    private final Integer code;

    @JsonValue
    private final String description;

    public static ProfessionalTitle fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ProfessionalTitle title : values()) {
            if (title.getCode().equals(code)) {
                return title;
            }
        }
        return null;
    }
}