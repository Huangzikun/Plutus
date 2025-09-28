package com.glc.plutus.handler;

import com.glc.plutus.enums.ProfessionalTitle;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@MappedTypes(ProfessionalTitle.class)
public class ProfessionalTitleHandler extends BaseTypeHandler<ProfessionalTitle> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, ProfessionalTitle parameter, JdbcType jdbcType) throws SQLException {
        ps.setInt(i, parameter.getCode());
    }

    @Override
    public ProfessionalTitle getNullableResult(ResultSet rs, String columnName) throws SQLException {
        Integer code = rs.getInt(columnName);
        return rs.wasNull() ? null : ProfessionalTitle.fromCode(code);
    }

    @Override
    public ProfessionalTitle getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        Integer code = rs.getInt(columnIndex);
        return rs.wasNull() ? null : ProfessionalTitle.fromCode(code);
    }

    @Override
    public ProfessionalTitle getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        Integer code = cs.getInt(columnIndex);
        return cs.wasNull() ? null : ProfessionalTitle.fromCode(code);
    }
}