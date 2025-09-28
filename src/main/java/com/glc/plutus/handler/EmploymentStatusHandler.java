package com.glc.plutus.handler;

import com.glc.plutus.enums.EmploymentStatus;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@MappedTypes(EmploymentStatus.class)
public class EmploymentStatusHandler extends BaseTypeHandler<EmploymentStatus> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, EmploymentStatus parameter, JdbcType jdbcType) throws SQLException {
        ps.setInt(i, parameter.getCode());
    }

    @Override
    public EmploymentStatus getNullableResult(ResultSet rs, String columnName) throws SQLException {
        Integer code = rs.getInt(columnName);
        return rs.wasNull() ? null : EmploymentStatus.fromCode(code);
    }

    @Override
    public EmploymentStatus getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        Integer code = rs.getInt(columnIndex);
        return rs.wasNull() ? null : EmploymentStatus.fromCode(code);
    }

    @Override
    public EmploymentStatus getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        Integer code = cs.getInt(columnIndex);
        return cs.wasNull() ? null : EmploymentStatus.fromCode(code);
    }
}