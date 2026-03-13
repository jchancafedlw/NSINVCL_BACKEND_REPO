package gob.osinergmin.scop3.inventarios.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.scop3.inventarios.dto.DatosUsuarioUnidadDTO;
import gob.osinergmin.scop3.inventarios.mapper.DatosUsuarioUnidadMapper;
import gob.osinergmin.scop3.inventarios.repository.DatosUsuarioUnidadRepository;
import gob.osinergmin.scop3.inventarios.service.DatosUsuarioUnidadService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class DatosUsuarioUnidadServiceImpl implements DatosUsuarioUnidadService {

    private final DatosUsuarioUnidadRepository repository;

    public DatosUsuarioUnidadServiceImpl(DatosUsuarioUnidadRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<DatosUsuarioUnidadDTO> obtenerPorLogin(String login) {
        return repository.obtenerPorLogin(login)
                .map(DatosUsuarioUnidadMapper::toDto);
    }

    @Override
    public List<DatosUsuarioUnidadDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(DatosUsuarioUnidadMapper::toDto)
                .toList();
    }
}