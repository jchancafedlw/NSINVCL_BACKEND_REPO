package gob.osinergmin.scop3.inventarios.service;

import gob.osinergmin.scop3.inventarios.dto.SfhFsclzdresDTO;

import java.util.List;

public interface SfhFsclzdresService {
    List<SfhFsclzdresDTO> buscarPorUnidad(Long undadId);
}
