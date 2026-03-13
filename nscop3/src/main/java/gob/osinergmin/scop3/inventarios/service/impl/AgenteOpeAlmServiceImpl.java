package gob.osinergmin.scop3.inventarios.service.impl;

import gob.osinergmin.scop3.inventarios.dto.AgenteOpeAlmDTO;
import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.exception.DuplicateEntityException;
import gob.osinergmin.scop3.inventarios.mapper.AgenteOpeAlmMapper;
import gob.osinergmin.scop3.inventarios.model.AgenteOpeAlm;
import gob.osinergmin.scop3.inventarios.repository.AgenteOpeAlmRepository;
import gob.osinergmin.scop3.inventarios.request.DesactivarAgenteRequest;
import gob.osinergmin.scop3.inventarios.request.RegistrarAgenteRequest;
import gob.osinergmin.scop3.inventarios.service.AgenteOpeAlmService;
import gob.osinergmin.scop3.inventarios.service.SfhUnddesOprtvasService;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import gob.osinergmin.scop3.inventarios.util.Util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AgenteOpeAlmServiceImpl implements AgenteOpeAlmService {

    private static final Logger logger = LogManager.getLogger(AgenteOpeAlmServiceImpl.class);
    
    private static final String USUARIO_SISTEMA = "sistema";
    private static final String IP_LOCAL = "127.0.0.1";
    private static final int TIPO_PRODUCTO_DEFAULT = 1;
    private static final int ACTIVO_DEFAULT = 1;
    
    private static final String LOG_BUSCAR_AGENTE_ID = "Buscando agente por ID: {}";
    private static final String LOG_AGENTE_ENCONTRADO = "Agente encontrado: {}";
    private static final String LOG_AGENTE_NO_ENCONTRADO = "No se encontro agente con ID: {}";
    private static final String LOG_GUARDANDO_AGENTE = "Guardando nuevo agente...";
    private static final String LOG_AGENTE_GUARDADO = "Agente guardado con ID: {}";
    private static final String LOG_MARCANDO_INACTIVO = "Marcando como ELIMINADO al agente con ID: {}";
    private static final String LOG_AGENTE_DESACTVIVAR = "Marcando como INACTIVO al agente con ID: {}";

    private static final String LOG_AGENTE_INACTIVO = "Agente con ID {} marcado como INACTIVO correctamente";
    private static final String LOG_BUSCAR_UNI_OPE_ID = "Buscando agente por uniOpeId: {}";
    
    private final AgenteOpeAlmRepository repository;
    private final SfhUnddesOprtvasService unddesService;

    @Autowired
    public AgenteOpeAlmServiceImpl(AgenteOpeAlmRepository repository, 
                                   SfhUnddesOprtvasService unddesService) {
        this.repository = repository;
        this.unddesService = unddesService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenteOpeAlmDTO> listarTodos() {
        ////Util.validarSesion();
        logger.info("Listando todos los agentes con estado ACTIVO ({})", Constantes.ESTADO_ACTIVO);

        List<AgenteOpeAlmDTO> agentes = repository.findByEstadoOrderByIdDesc(Constantes.ESTADO_ACTIVO)
                .stream()
                .map(AgenteOpeAlmMapper::toDto)
                .collect(Collectors.toList());

        for (AgenteOpeAlmDTO agente : agentes) {
            SfhUnddesOprtvasDTO unidad = unddesService.buscarPorUniOpeId(agente.getUniOpeId());
            if (unidad != null) {
                agente.setActividadCod(unidad.getActividadId());
                agente.setActividadDesc(unidad.getDescripcion());
                agente.setRazonSocial(unidad.getNombreUnidad());
                agente.setCodigoOsinerg(unidad.getCodigoOsinerg());
            }
        }

        logger.debug("Se encontraron {} agentes activos", agentes.size());
        return agentes;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenteOpeAlmDTO> obtenerAgentesPorIdUniOpePadre(Long id) {
        logger.info("Listando todos los agentes con estado ACTIVO ({})", Constantes.ESTADO_ACTIVO);

        List<AgenteOpeAlmDTO> agentes = repository.findByUniOpePadreId(id)
                .stream()
                .map(AgenteOpeAlmMapper::toDto)
                .collect(Collectors.toList());

        for (AgenteOpeAlmDTO agente : agentes) {
            SfhUnddesOprtvasDTO unidad = unddesService.buscarPorUniOpeId(agente.getUniOpeId());
            if (unidad != null) {
                agente.setActividadCod(unidad.getActividadId());
                agente.setActividadDesc(unidad.getDescripcion());
                agente.setRazonSocial(unidad.getNombreUnidad());
                agente.setCodigoOsinerg(unidad.getCodigoOsinerg());
            }
        }

        logger.debug("Se encontraron {} agentes activos", agentes.size());
        return agentes;
    }

    @Override
    @Transactional(readOnly = true)
    public AgenteOpeAlmDTO obtenerPorId(Long id) {
       // //Util.validarSesion();
        validarParametroId(id);

        logger.info(LOG_BUSCAR_AGENTE_ID, id);

        return repository.findById(id)
                .map(agente -> {
                    logger.debug(LOG_AGENTE_ENCONTRADO, agente);
                    AgenteOpeAlmDTO dto = AgenteOpeAlmMapper.toDto(agente);

                    // Buscar unidad operativa y setear datos adicionales
                    SfhUnddesOprtvasDTO unidad = unddesService.buscarPorUniOpeId(dto.getUniOpeId());
                    if (unidad != null) {
                        dto.setActividadCod(unidad.getActividadId());
                        dto.setActividadDesc(unidad.getDescripcion());
                        dto.setRazonSocial(unidad.getNombreUnidad());
                    }

                    return dto;
                })
                .orElseThrow(() -> {
                    logger.warn(LOG_AGENTE_NO_ENCONTRADO, id);
                    return new DataNotFoundException("No se encontro el agente con ID " + id);
                });
    }


    @Override
    @Transactional
    public AgenteOpeAlmDTO guardar(AgenteOpeAlmDTO dto) {
       // //Util.validarSesion();

        validarDtoParaGuardar(dto);
        
        logger.info(LOG_GUARDANDO_AGENTE);
        logger.debug("DTO recibido: {}", dto);

        AgenteOpeAlm entidad = AgenteOpeAlmMapper.toEntityForCreate(dto);
        AgenteOpeAlm entidadGuardada = repository.save(entidad);

        logger.info(LOG_AGENTE_GUARDADO, entidadGuardada.getId());
        return AgenteOpeAlmMapper.toDto(entidadGuardada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
       // //Util.validarSesion();
        validarParametroId(id);
        
        logger.info(LOG_AGENTE_DESACTVIVAR, id);

        AgenteOpeAlm entidad = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error(LOG_AGENTE_NO_ENCONTRADO, id);
                    return new DataNotFoundException("No se encontro el agente con ID " + id);
                });

        entidad.setEstado(Constantes.ESTADO_INACTIVO);
        entidad.setFechaModificacion(new Date());
        entidad.setUsuarioModificacion(USUARIO_SISTEMA);
        
        repository.save(entidad);

        logger.info(LOG_AGENTE_INACTIVO, id);
    }
    
    @Override
    @Transactional
    public void desactivarActivarAgente(DesactivarAgenteRequest request) {
       // //Util.validarSesion();
        validarParametroId(request.getId());

        logger.info(LOG_MARCANDO_INACTIVO, request.getId());

        AgenteOpeAlm entidad = repository.findById(request.getId())
                .orElseThrow(() -> {
                    logger.error(LOG_AGENTE_NO_ENCONTRADO, request.getId());
                    return new DataNotFoundException("No se encontro el agente con ID " + request.getId());
                });

        int nuevoEstado = request.getFlag() == 1 ? Constantes.AGENTE_DESACTIVO : Constantes.AGENTE_ACTIVO;
        Date fechaActual = new Date();

        // Actualizar hijos si existen
        List<AgenteOpeAlm> hijos = repository.findByUniOpePadreId(entidad.getUniOpeId());
        if (hijos != null && !hijos.isEmpty()) {
            for (AgenteOpeAlm hijo : hijos) {
                hijo.setActivo(request.getFlag() == 1 ? Constantes.AGENTE_DESACTIVO : Constantes.AGENTE_ACTIVO);
                hijo.setFechaModificacion(fechaActual);
                hijo.setUsuarioModificacion(USUARIO_SISTEMA);
                repository.save(hijo);
            }
        }

        // Actualizar entidad principal
        entidad.setActivo(nuevoEstado);
        entidad.setFechaModificacion(fechaActual);
        entidad.setUsuarioModificacion(USUARIO_SISTEMA);
        repository.save(entidad);

        logger.info(LOG_AGENTE_INACTIVO, request.getId());
    }

    @Override
    @Transactional
    public AgenteOpeAlmDTO buscarYRegistrar(RegistrarAgenteRequest request) {

        validarCodigoOsinerg(request.getCodOsinerg());

        logger.info("Buscando y registrando agente con codigo OSINERG: {}", request.getCodOsinerg());

        SfhUnddesOprtvasDTO unidad = unddesService.buscarPorCodigoOsinerg(request.getCodOsinerg());

        if (unidad == null) {
            logger.warn("No se encontro agente con OSINERG: {}", request.getCodOsinerg());
            throw new DataNotFoundException("No se encontro unidad operativa con codigo OSINERG: " + request.getCodOsinerg());
        }

        AgenteOpeAlm existente = validarAgenteExistente(unidad.getUniOpeId());
        AgenteOpeAlm agenteGuardado;

        if (existente != null) {
            agenteGuardado = existente;
        } else {
            AgenteOpeAlm nuevoAgente = crearNuevoAgente(unidad.getUniOpeId(), request.getUniOpeId());
            agenteGuardado = repository.save(nuevoAgente);
        }

        logger.info("Agente registrado o reactivado exitosamente con ID: {} para uniOpeId: {}", 
                    agenteGuardado.getId(), unidad.getUniOpeId());

        return AgenteOpeAlmMapper.toDto(agenteGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public AgenteOpeAlmDTO buscarPorUniOpeId(Long uniOpeId) {
       // //Util.validarSesion();

        validarParametroUniOpeId(uniOpeId);
        
        logger.info(LOG_BUSCAR_UNI_OPE_ID, uniOpeId);

        AgenteOpeAlm entidad = repository.findByUniOpeId(uniOpeId)
                .orElseThrow(() -> {
                    logger.warn("No se encontro agente con uniOpeId: {}", uniOpeId);
                    return new DataNotFoundException("No se encontro agente con uniOpeId: " + uniOpeId);
                });

        logger.debug("Agente encontrado con uniOpeId: {}", uniOpeId);
        return AgenteOpeAlmMapper.toDto(entidad);
    }

    private void validarParametroId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un valor positivo");
        }
    }

    private void validarParametroUniOpeId(Long uniOpeId) {
        if (uniOpeId == null || uniOpeId <= 0) {
            throw new IllegalArgumentException("El uniOpeId debe ser un valor positivo");
        }
    }

    private void validarDtoParaGuardar(AgenteOpeAlmDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("El DTO no puede ser null");
        }
        
        if (dto.getUniOpeId() == null || dto.getUniOpeId() <= 0) {
            throw new IllegalArgumentException("El uniOpeId es requerido y debe ser positivo");
        }
    }

    private void validarCodigoOsinerg(String codigoOsinerg) {
        if (codigoOsinerg == null || codigoOsinerg.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo OSINERG no puede estar vacÃ­o");
        }
    }

    private AgenteOpeAlm validarAgenteExistente(Long uniOpeId) {
        Optional<AgenteOpeAlm> existente = repository.findByUniOpeId(uniOpeId);

        if (existente.isPresent()) {
            AgenteOpeAlm agente = existente.get();

            if ("A".equalsIgnoreCase(agente.getEstado())) {
                logger.warn("Ya existe un agente ACTIVO con uniOpeId: {}", uniOpeId);
                throw new DuplicateEntityException(
                    "Ya existe un agente registrado con uniOpeId: " + uniOpeId
                );
            } else if ("I".equalsIgnoreCase(agente.getEstado())) {
                logger.info("Agente con uniOpeId {} está inactivo, reactivando...", uniOpeId);
                agente.setEstado("A");
                return repository.save(agente);
            }
        }

        return null; // no existe
    }


    private AgenteOpeAlm crearNuevoAgente(Long uniOpeId, Long uniOpePadre) {
        Date ahora = new Date();
        
        AgenteOpeAlm.AgenteOpeAlmBuilder builder = AgenteOpeAlm.builder()
                .uniOpeId(uniOpeId)
                .activo(ACTIVO_DEFAULT)
                .tipoProducto(TIPO_PRODUCTO_DEFAULT)
                .estado(Constantes.ESTADO_ACTIVO)
                .usuarioCreacion(USUARIO_SISTEMA)
                .ipCreacion(IP_LOCAL)
                .fechaCreacion(ahora);

        if (uniOpePadre != null) {
            builder.uniOpePadreId(uniOpePadre);
        }
        return builder.build();
    }
}