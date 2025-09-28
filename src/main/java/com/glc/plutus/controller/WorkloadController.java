package com.glc.plutus.controller;

import com.glc.plutus.common.ApiResponse;
import com.glc.plutus.common.PageResult;
import com.glc.plutus.common.Pagination;
import com.glc.plutus.entity.Workload;
import com.glc.plutus.mapper.WorkloadMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/workload")
public class WorkloadController {

    private final WorkloadMapper workloadMapper;

    public WorkloadController(WorkloadMapper workloadMapper) {
        this.workloadMapper = workloadMapper;
    }

    @GetMapping("/list")
    public ApiResponse<PageResult<Workload>> getWorkloadList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {

        int offset = (page - 1) * pageSize;
        List<Workload> list = workloadMapper.findByPage(offset, pageSize);
        long total = workloadMapper.countTotal();

        Pagination pagination = new Pagination(page, pageSize, total);
        PageResult<Workload> result = new PageResult<>(list, pagination);

        return ApiResponse.success(result);
    }
}