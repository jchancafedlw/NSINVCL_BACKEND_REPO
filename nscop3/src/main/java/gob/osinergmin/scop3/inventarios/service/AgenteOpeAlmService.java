package gob.osinergmin.scop3.inventarios.service;

import gob.osinergmin.scop3.inventarios.dto.AgenteOpeAlmDTO;
import gob.osinergmin.scop3.inventarios.request.DesactivarAgenteRequest;
import gob.osinergmin.scop3.inventarios.request.RegistrarAgenteRequest;

import java.util.List;

public interface AgenteOpeAlmService {
    List<AgenteOpeAlmDTO> listarTodos();
    List<AgenteOpeAlmDTO> obtenerAgentesPorIdUniOpePadre(Long id);

    AgenteOpeAlmDTO obtenerPorId(Long id);
    AgenteOpeAlmDTO guardar(AgenteOpeAlmDTO dto);
    void eliminar(Long id);
    AgenteOpeAlmDTO buscarYRegistrar(RegistrarAgenteRequest request);
    AgenteOpeAlmDTO buscarPorUniOpeId(Long uniOpeId);
    void desactivarActivarAgente(DesactivarAgenteRequest request);


}