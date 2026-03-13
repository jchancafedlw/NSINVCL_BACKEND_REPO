package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;
import gob.osinergmin.scop3.inventarios.model.SfhUnddesOprtvas;

public class SfhUnddesOprtvasMapper {

    public static SfhUnddesOprtvasDTO toDto(SfhUnddesOprtvas entity) {
        return SfhUnddesOprtvasDTO.builder()
        		.uniOpeId(entity.getUniOpeId())
                .codigoOsinerg(entity.getCodigoOsinerg())
                .uniOpeTipo(entity.getUniOpeTipo())
                .nombreUnidad(entity.getNombreUnidad())
                .direccion(entity.getDireccion())
                .actividadId(entity.getActividadId())
                .descripcion(entity.getDescripcion())
                .email(entity.getEmail())
                .build();
    }
}
