package gob.osinergmin.scop3.inventarios.mapper;

import gob.osinergmin.scop3.inventarios.dto.SfhFsclzdresDTO;
import gob.osinergmin.scop3.inventarios.model.SfhFsclzdresView;

public class SfhFsclzdresMapper {

    public static SfhFsclzdresDTO toDto(SfhFsclzdresView entity) {
        if (entity == null) {
            return null;
        }

        return SfhFsclzdresDTO.builder()
                .codigo(entity.getCodigo())
                .nombres(entity.getNombres())
                .apellidos(entity.getApellidos())
                .email(entity.getEmail())
                .undadId(entity.getUndadId())
                .build();
    }
}
