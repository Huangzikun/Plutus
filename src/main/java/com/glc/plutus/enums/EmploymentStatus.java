package com.glc.plutus.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EmploymentStatus {
    EMPLOYED(1, "在职"),
    NEW_EMPLOYEE(2, "新入职半年");

    private final Integer code;

    @JsonValue
    private final String description;

    public static EmploymentStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (EmploymentStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}