package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;

public class InventarioLiquidoMapper {
    public static InventarioLiquidoDTO toDto(InventarioLiquido entity) {
        return InventarioLiquidoDTO.builder()
                .cdgo(entity.getCdgo())
                .uniOpeId(entity.getUniOpeId())
                .fechaInventario(entity.getFechaInventario())
                .fechaCierre(entity.getFechaCierre())
                .estado(entity.getEstado())
                .usuarioCreador(entity.getUsuarioCreador())
                .fechaCreacion(entity.getFechaCreacion())
                .usuarioModificador(entity.getUsuarioModificador())
                .fechaModificacion(entity.getFechaModificacion())
                .build();
    }
}