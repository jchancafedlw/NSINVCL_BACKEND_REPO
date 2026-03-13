package gob.osinergmin.scop3.inventarios.service.impl;

import gob.osinergmin.scop3.inventarios.dto.SfhFsclzdresDTO;
import gob.osinergmin.scop3.inventarios.mapper.SfhFsclzdresMapper;
import gob.osinergmin.scop3.inventarios.model.SfhFsclzdresView;
import gob.osinergmin.scop3.inventarios.repository.SfhFsclzdresRepository;
import gob.osinergmin.scop3.inventarios.service.SfhFsclzdresService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SfhFsclzdresServiceImpl implements SfhFsclzdresService {

    private final SfhFsclzdresRepository repository;

    public SfhFsclzdresServiceImpl(SfhFsclzdresRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<SfhFsclzdresDTO> buscarPorUnidad(Long undadId) {
        List<SfhFsclzdresView> entities = repository.findByUndadId(undadId);
        return entities.stream()
                .map(SfhFsclzdresMapper::toDto)
                .collect(Collectors.toList());
    }
}
