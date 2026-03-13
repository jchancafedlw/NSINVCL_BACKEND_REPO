package gob.osinergmin.scop3.inventarios.mapper;

import java.math.BigDecimal;
import java.util.Map;

import gob.osinergmin.scop3.inventarios.dto.DetalleProductoLiquidoDTO;

public class DetalleProductoLiquidoMapper {
    public static DetalleProductoLiquidoDTO fromMap(Map<String, Object> row) {
        return DetalleProductoLiquidoDTO.builder()
                .id(row.get("ID") != null ? ((Number) row.get("ID")).longValue() : null)
                .codigo((String) row.get("CODIGO"))
                .descripcion((String) row.get("DESCRIPCION"))
                //.puoCanmax(asBigDecimal(row.get("PUO_CANMAX")))
                .existenciaObs(asBigDecimal(row.get("EXISTENCIA_OBS")))
                .volumenObs(asBigDecimal(row.get("VOLUMEN_OBS")))
                .existenciaCor(asBigDecimal(row.get("EXSTNCIA_COR")))
                .volumenCor(asBigDecimal(row.get("VLMEN_COR")))
                .build();
    }

    private static BigDecimal asBigDecimal(Object obj) {
        return obj != null ? new BigDecimal(obj.toString()) : null;
    }
}