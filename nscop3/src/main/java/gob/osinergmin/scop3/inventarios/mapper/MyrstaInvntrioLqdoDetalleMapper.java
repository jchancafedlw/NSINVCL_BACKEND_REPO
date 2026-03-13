package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.MyrstaInvntrioLqdoDetalleDTO;
import gob.osinergmin.scop3.inventarios.model.MyrstaInvntrioLqdoDetalle;

public class MyrstaInvntrioLqdoDetalleMapper {

    public static MyrstaInvntrioLqdoDetalleDTO toDto(MyrstaInvntrioLqdoDetalle entity) {
        return MyrstaInvntrioLqdoDetalleDTO.builder()
                .cdgo(entity.getCdgo())
                .myrstaId(entity.getMyrstaId())
                .inventarioId(entity.getInventarioId())
                .usuarioCreador(entity.getUsuarioCreador())
                .fechaCreacion(entity.getFechaCreacion())
                .usuarioModificador(entity.getUsuarioModificador())
                .fechaModificacion(entity.getFechaModificacion())
                .idInventarioLqdoObservacion(entity.getIdInventarioLqdoObservacion())
                .build();
    }
    
    public static MyrstaInvntrioLqdoDetalle toEntity(MyrstaInvntrioLqdoDetalleDTO dto) {
        MyrstaInvntrioLqdoDetalle entity = new MyrstaInvntrioLqdoDetalle();
        entity.setCdgo(dto.getCdgo());
        entity.setMyrstaId(dto.getMyrstaId());
        entity.setInventarioId(dto.getInventarioId());
        entity.setUsuarioCreador(dto.getUsuarioCreador());
        entity.setFechaCreacion(dto.getFechaCreacion());
        entity.setUsuarioModificador(dto.getUsuarioModificador());
        entity.setFechaModificacion(dto.getFechaModificacion());
        entity.setIdInventarioLqdoObservacion(dto.getIdInventarioLqdoObservacion());
        return entity;
    }
}