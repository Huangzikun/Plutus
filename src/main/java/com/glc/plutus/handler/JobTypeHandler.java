package com.glc.plutus.handler;

import com.glc.plutus.enums.JobType;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@MappedTypes(JobType.class)
public class JobTypeHandler extends BaseTypeHandler<JobType> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, JobType parameter, JdbcType jdbcType) throws SQLException {
        ps.setInt(i, parameter.getCode());
    }

    @Override
    public JobType getNullableResult(ResultSet rs, String columnName) throws SQLException {
        Integer code = rs.getInt(columnName);
        return rs.wasNull() ? null : JobType.fromCode(code);
    }

    @Override
    public JobType getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        Integer code = rs.getInt(columnIndex);
        return rs.wasNull() ? null : JobType.fromCode(code);
    }

    @Override
    public JobType getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        Integer code = cs.getInt(columnIndex);
        return cs.wasNull() ? null : JobType.fromCode(code);
    }
}