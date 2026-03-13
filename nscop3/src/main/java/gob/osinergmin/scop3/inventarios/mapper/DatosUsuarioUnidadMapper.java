package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.DatosUsuarioUnidadDTO;
import gob.osinergmin.scop3.inventarios.model.DatosUsuarioUnidad;

public class DatosUsuarioUnidadMapper {
    public static DatosUsuarioUnidadDTO toDto(DatosUsuarioUnidad entity) {
        DatosUsuarioUnidadDTO dto = new DatosUsuarioUnidadDTO();
        dto.setId(entity.getId());
        dto.setLogin(entity.getLogin());
        dto.setNombre(entity.getNombre());
        dto.setUnidadOperativaId(entity.getUnidadOperativaId());
        dto.setUnidadOperativa(entity.getUnidadOperativa());
        dto.setDireccion(entity.getDireccion());
        dto.setCodigoDgh(entity.getCodigoDgh());
        dto.setCodigoOsinerg(entity.getCodigoOsinerg());
        dto.setTipoUsuario(entity.getTipoUsuario());
        dto.setActividadId(entity.getActividadId());
        dto.setActividad(entity.getActividad());
        dto.setRuc(entity.getRuc());
        dto.setUbigeo(entity.getUbigeo());
        dto.setEmail(entity.getEmail());
        dto.setEstadoRho(entity.getEstadoRho());
        dto.setCodigoActividad(entity.getCodigoActividad());
        return dto;
    }
}
