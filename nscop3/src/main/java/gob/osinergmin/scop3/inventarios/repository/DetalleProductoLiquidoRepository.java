package gob.osinergmin.scop3.inventarios.repository;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import gob.osinergmin.scop3.inventarios.request.DetalleProductoRequest;

import org.springframework.jdbc.core.ColumnMapRowMapper;

import oracle.jdbc.OracleTypes;

@Repository
public class DetalleProductoLiquidoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> ejecutarProcedure(DetalleProductoRequest request) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("SCOP_OBT_INVNTRIO_LQDO_DET_PRC")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("p_fcha_inventario", Types.VARCHAR),
                        new SqlParameter("p_uniope_id", Types.VARCHAR),
                        new SqlParameter("p_myrsta_id", Types.VARCHAR),
                        new SqlOutParameter("p_resultado", OracleTypes.CURSOR,
                            new ColumnMapRowMapper()) 
                );

        Map<String, Object> params = new HashMap<>();
        params.put("p_fcha_inventario", request.getFecha());
        params.put("p_uniope_id", request.getUniOpeIdPadre());
        params.put("p_myrsta_id", request.getUniOpeId());

        Map<String, Object> result = jdbcCall.execute(params);

        return (List<Map<String, Object>>) result.get("p_resultado");
    }
}

