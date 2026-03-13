package gob.osinergmin.scop3.inventarios.service;

import java.util.Optional;

import gob.osinergmin.scop3.inventarios.dto.SegUsuarioDTO;

public interface SegUsuarioService {
    Optional<SegUsuarioDTO> obtenerPorLogin(String login);
}
