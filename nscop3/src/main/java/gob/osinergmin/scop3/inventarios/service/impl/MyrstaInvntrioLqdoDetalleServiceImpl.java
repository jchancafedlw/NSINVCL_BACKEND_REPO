package gob.osinergmin.scop3.inventarios.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gob.osinergmin.scop3.inventarios.dto.MyrstaInvntrioLqdoDetalleDTO;
import gob.osinergmin.scop3.inventarios.mapper.MyrstaInvntrioLqdoDetalleMapper;
import gob.osinergmin.scop3.inventarios.repository.MyrstaInvntrioLqdoDetalleRepository;
import gob.osinergmin.scop3.inventarios.service.MyrstaInvntrioLqdoDetalleService;

@Service
public class MyrstaInvntrioLqdoDetalleServiceImpl implements MyrstaInvntrioLqdoDetalleService {

    @Autowired
    private MyrstaInvntrioLqdoDetalleRepository repository;

    @Override
    public List<MyrstaInvntrioLqdoDetalleDTO> buscarPorMyrstaId(Long myrstaId) {
        return repository.findByMyrstaId(myrstaId).stream()
                .map(MyrstaInvntrioLqdoDetalleMapper::toDto)
                .collect(Collectors.toList());
    }
}

