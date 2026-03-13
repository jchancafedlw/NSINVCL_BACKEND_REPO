package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.DetalleInventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.model.DetalleInventarioLiquido;

public class DetalleInventarioLiquidoMapper {
    public static DetalleInventarioLiquido toEntity(DetalleInventarioLiquidoDTO dto) {
        return DetalleInventarioLiquido.builder()
                .id(dto.getId())
                .productoId(dto.getProductoId())
                .myrstaInventarioId(dto.getMyrstaInventarioId())
                .existencia(dto.getExistencia())
                .volumen(dto.getVolumen())
                .existenciaCorregida(dto.getExistenciaCorregida())
                .volumenCorregido(dto.getVolumenCorregido())
                .build();
    }

    public static DetalleInventarioLiquidoDTO toDto(DetalleInventarioLiquido entity) {
        return DetalleInventarioLiquidoDTO.builder()
                .id(entity.getId())
                .productoId(entity.getProductoId())
                .myrstaInventarioId(entity.getMyrstaInventarioId())
                .existencia(entity.getExistencia())
                .volumen(entity.getVolumen())
                .existenciaCorregida(entity.getExistenciaCorregida())
                .volumenCorregido(entity.getVolumenCorregido())
                .build();
    }
}
