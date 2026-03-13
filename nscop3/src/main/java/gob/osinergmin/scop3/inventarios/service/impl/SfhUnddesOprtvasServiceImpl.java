package gob.osinergmin.scop3.inventarios.service.impl;

import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;
import gob.osinergmin.scop3.inventarios.mapper.SfhUnddesOprtvasMapper;
import gob.osinergmin.scop3.inventarios.model.SfhUnddesOprtvas;
import gob.osinergmin.scop3.inventarios.repository.SfhUnddesOprtvasRepository;
import gob.osinergmin.scop3.inventarios.service.SfhUnddesOprtvasService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class SfhUnddesOprtvasServiceImpl implements SfhUnddesOprtvasService {

    private static final Logger logger = LogManager.getLogger(SfhUnddesOprtvasServiceImpl.class);

    
    @Autowired
    private SfhUnddesOprtvasRepository repository;

    @Override
    public SfhUnddesOprtvasDTO buscarPorCodigoOsinerg(String codigo) {
        return repository.findByCodigoOsinerg(codigo)
                .map(SfhUnddesOprtvasMapper::toDto)
                .orElse(null);
    }
    
    @Override
    public SfhUnddesOprtvasDTO buscarPorUniOpeId(Long uniOpeId) {
        SfhUnddesOprtvas entidad = repository.findByUniOpeId(uniOpeId)
        		.orElse(null);
        return SfhUnddesOprtvasMapper.toDto(entidad);
    }
}


