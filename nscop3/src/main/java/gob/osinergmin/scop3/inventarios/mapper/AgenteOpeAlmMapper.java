package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.model.AgenteOpeAlm;
import gob.osinergmin.scop3.inventarios.dto.AgenteOpeAlmDTO;

public class AgenteOpeAlmMapper {

    public static AgenteOpeAlmDTO toDto(AgenteOpeAlm entity) {
        return AgenteOpeAlmDTO.builder()
                .id(entity.getId())
                .uniOpeId(entity.getUniOpeId())
                .activo(entity.getActivo())
                .uniOpePadreId(entity.getUniOpePadreId())
                .tipoProducto(entity.getTipoProducto())
                .estado(entity.getEstado())
                .usuarioCreacion(entity.getUsuarioCreacion())
                .ipCreacion(entity.getIpCreacion())
                .fechaCreacion(entity.getFechaCreacion())
                .usuarioModificacion(entity.getUsuarioModificacion())
                .ipModificacion(entity.getIpModificacion())
                .fechaModificacion(entity.getFechaModificacion())
                .build();
    }

    public static AgenteOpeAlm toEntity(AgenteOpeAlmDTO dto) {
        return AgenteOpeAlm.builder()
                .id(dto.getId())
                .uniOpeId(dto.getUniOpeId())
                .activo(dto.getActivo())
                .uniOpePadreId(dto.getUniOpePadreId())
                .tipoProducto(dto.getTipoProducto())
                .estado(dto.getEstado())
                .usuarioCreacion(dto.getUsuarioCreacion())
                .ipCreacion(dto.getIpCreacion())
                .fechaCreacion(dto.getFechaCreacion())
                .usuarioModificacion(dto.getUsuarioModificacion())
                .ipModificacion(dto.getIpModificacion())
                .fechaModificacion(dto.getFechaModificacion())
                .build();
    }
    
    public static AgenteOpeAlm toEntityForCreate(AgenteOpeAlmDTO dto) {
        return AgenteOpeAlm.builder()
                .uniOpeId(dto.getUniOpeId())
                .activo(dto.getActivo())
                .uniOpePadreId(dto.getUniOpePadreId())
                .tipoProducto(dto.getTipoProducto())
                .estado(dto.getEstado())
                .usuarioCreacion(dto.getUsuarioCreacion())
                .ipCreacion(dto.getIpCreacion())
                .fechaCreacion(dto.getFechaCreacion())
                .usuarioModificacion(dto.getUsuarioModificacion())
                .ipModificacion(dto.getIpModificacion())
                .fechaModificacion(dto.getFechaModificacion())
                .build();
    }

    
}
