package com.glc.plutus.mapper;

import com.glc.plutus.entity.Workload;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WorkloadMapper {

    List<Workload> findByPage(@Param("offset") int offset, @Param("limit") int limit);

    int countTotal();
}