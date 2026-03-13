package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.ScopInntrioLiquiXAgenteDTO;
import gob.osinergmin.scop3.inventarios.model.ScopInntrioLiquiXAgenteView;

public class ScopInntrioLiquiXAgenteMapper {

    public static ScopInntrioLiquiXAgenteDTO toDto(ScopInntrioLiquiXAgenteView entity) {
        if (entity == null) {
            return null;
        }

        return ScopInntrioLiquiXAgenteDTO.builder()
                .uniopeId(entity.getUniopeId())
                .uniopePadreId(entity.getUniopePadreId())
                .fechaInventario(entity.getFechaInventario())
                .fechaCierre(entity.getFechaCierre())
                .estado(entity.getEstado())
                .tipoProducto(entity.getTipoProducto())
                .build();
    }
}
