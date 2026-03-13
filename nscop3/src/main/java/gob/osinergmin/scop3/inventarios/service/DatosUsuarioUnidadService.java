package gob.osinergmin.scop3.inventarios.service;

import gob.osinergmin.scop3.inventarios.dto.DatosUsuarioUnidadDTO;

import java.util.List;
import java.util.Optional;

public interface DatosUsuarioUnidadService {
    Optional<DatosUsuarioUnidadDTO> obtenerPorLogin(String login);
    List<DatosUsuarioUnidadDTO> listarTodos();

}
