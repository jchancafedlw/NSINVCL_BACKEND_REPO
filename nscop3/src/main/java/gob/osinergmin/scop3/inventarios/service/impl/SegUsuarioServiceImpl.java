package gob.osinergmin.scop3.inventarios.service.impl;

import org.springframework.stereotype.Service;

import gob.osinergmin.scop3.inventarios.dto.DatosUsuarioUnidadDTO;
import gob.osinergmin.scop3.inventarios.dto.SegUsuarioDTO;
import gob.osinergmin.scop3.inventarios.repository.SegUsuarioRepository;
import gob.osinergmin.scop3.inventarios.service.SegUsuarioService;

import java.util.Optional;

@Service
public class SegUsuarioServiceImpl implements SegUsuarioService {

    private final SegUsuarioRepository segUsuarioRepository;

    public SegUsuarioServiceImpl(SegUsuarioRepository segUsuarioRepository) {
        this.segUsuarioRepository = segUsuarioRepository;
    }

    @Override
    public Optional<SegUsuarioDTO> obtenerPorLogin(String login) {
    	Optional<Object> resultado = segUsuarioRepository.findDatosUsuarioByLogin(login);

    	return resultado.map(obj -> {
    	    Object[] row = (Object[]) obj;

    	    String loginUsuario = row[0] != null ? row[0].toString() : null;
    	    String nombre = row[1] != null ? row[1].toString() : null;
    	    String tipoUsuario = row[2] != null ? row[2].toString() : null;

    	    return new SegUsuarioDTO(loginUsuario, nombre, tipoUsuario);
    	});

    }


}
