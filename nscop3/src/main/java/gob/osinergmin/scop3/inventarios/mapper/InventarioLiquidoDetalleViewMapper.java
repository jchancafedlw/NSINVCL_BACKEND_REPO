package gob.osinergmin.scop3.inventarios.mapper;

import java.math.BigDecimal;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDetalleViewDTO;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquidoDetalleView;

public class InventarioLiquidoDetalleViewMapper {

    public static InventarioLiquidoDetalleViewDTO toDto(InventarioLiquidoDetalleView entidad) {
        return InventarioLiquidoDetalleViewDTO.builder()
                .codigo(entidad.getCodigo())
                .fechaInventario(entidad.getFechaInventario())
                .fechaCierre(entidad.getFechaCierre())
                .codigoOsinergOperador(entidad.getCodigoOsinergPlanta())
                .operador(entidad.getPlanta())
                .codigoOsinergAlmacenador(entidad.getCodigoOsinergMayorista())
                .almacenador(entidad.getMayorista())
                .codEstado(entidad.getCodEstado())
                .estado(entidad.getEstado())
                .codigoProducto(entidad.getCodigoProducto())
                .producto(entidad.getProducto())
                .existencia_obs(entidad.getExistencia_obs())
                .volumen_obs(entidad.getVolumen_obs())
                .existencia_cor(entidad.getExistencia_cor())
                .volumen_cor(entidad.getVolumen_cor())
                .build();
    }
}
