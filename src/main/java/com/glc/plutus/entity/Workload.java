package com.glc.plutus.entity;

import com.glc.plutus.enums.EmploymentStatus;
import com.glc.plutus.enums.JobType;
import com.glc.plutus.enums.ProfessionalTitle;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class Workload {
    private Long id;
    private String semester;
    private String workloadName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private JobType jobType;
    private EmploymentStatus employmentStatus;
    private ProfessionalTitle professionalTitle;
    private Integer status;
    private Long userId;
    private Integer isDeleted;
}