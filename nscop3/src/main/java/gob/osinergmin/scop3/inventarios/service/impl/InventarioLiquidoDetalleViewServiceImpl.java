package gob.osinergmin.scop3.inventarios.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDetalleViewDTO;
import gob.osinergmin.scop3.inventarios.mapper.InventarioLiquidoDetalleViewMapper;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquidoDetalleView;
import gob.osinergmin.scop3.inventarios.repository.InventarioLiquidoDetalleViewRepository;
import gob.osinergmin.scop3.inventarios.request.InventarioLiquidoFiltroRequest;
import gob.osinergmin.scop3.inventarios.service.InventarioLiquidoDetalleViewService;
import gob.osinergmin.scop3.inventarios.util.Util;

@Service
public class InventarioLiquidoDetalleViewServiceImpl implements InventarioLiquidoDetalleViewService {

    private static final Logger logger = LogManager.getLogger(InventarioLiquidoDetalleViewServiceImpl.class);

    @Autowired
    private InventarioLiquidoDetalleViewRepository repository;

    @Override
    public List<InventarioLiquidoDetalleViewDTO> buscarTodos() {
        logger.info("Inicio - findAll inventarios líquidos detalle");
        
        try {
            // Validar sesion
            //Util.validarSesion();
            
            // Obtener todos los registros de la base de datos
            List<InventarioLiquidoDetalleView> inventarios = repository.findAll();
            
            // Convertir entidades a DTOs
            List<InventarioLiquidoDetalleViewDTO> result = inventarios.stream()
                .map(InventarioLiquidoDetalleViewMapper::toDto)
                .collect(Collectors.toList());
            
            logger.info("Fin - findAll. Total registros encontrados: {}", result.size());
            return result;
            
        } catch (Exception e) {
            logger.error("Error en findAll: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public List<InventarioLiquidoDetalleViewDTO> buscarPorFiltros(InventarioLiquidoFiltroRequest filtro) {
        logger.info("Inicio - buscarPorFiltros con filtros: myrstaId={}, uniOpeId={}, codEstado={}, fechaDesde={}, fechaHasta={}", 
                   filtro.getIdAlmacenador(), filtro.getIdOperador(), filtro.getCodEstado(), 
                   filtro.getFechaDesde(), filtro.getFechaHasta());
        
        try {
          //  //Util.validarSesion();

            // Buscar por filtros en la base de datos
            List<InventarioLiquidoDetalleView> inventarios = repository.buscarPorFiltros(
                filtro.getIdAlmacenador(),
                filtro.getIdOperador(),
                filtro.getCodEstado(),
                filtro.getFechaDesde(),
                filtro.getFechaHasta()
            );
            
            // Convertir entidades a DTOs
            List<InventarioLiquidoDetalleViewDTO> result = inventarios.stream()
                .map(InventarioLiquidoDetalleViewMapper::toDto)
                .collect(Collectors.toList());
            
            logger.info("Fin - buscarPorFiltros. Total registros encontrados: {}", result.size());
            return result;
            
        } catch (IllegalArgumentException e) {
            logger.error("Error de validacion en buscarPorFiltros: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Error en buscarPorFiltros: {}", e.getMessage(), e);
            throw e;
        }
    }
}