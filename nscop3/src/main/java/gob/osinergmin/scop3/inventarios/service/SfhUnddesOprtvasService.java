package gob.osinergmin.scop3.inventarios.service;


import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;

public interface SfhUnddesOprtvasService {
    SfhUnddesOprtvasDTO buscarPorCodigoOsinerg(String codigo);
    SfhUnddesOprtvasDTO buscarPorUniOpeId(Long uniOpeId);

}
