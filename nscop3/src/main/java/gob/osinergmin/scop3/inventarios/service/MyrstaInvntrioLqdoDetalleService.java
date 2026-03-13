package gob.osinergmin.scop3.inventarios.service;

import java.util.List;

import gob.osinergmin.scop3.inventarios.dto.MyrstaInvntrioLqdoDetalleDTO;

public interface MyrstaInvntrioLqdoDetalleService {
    List<MyrstaInvntrioLqdoDetalleDTO> buscarPorMyrstaId(Long myrstaId);
}