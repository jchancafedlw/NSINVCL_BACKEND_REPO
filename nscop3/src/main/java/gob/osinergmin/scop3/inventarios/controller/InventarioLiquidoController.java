package gob.osinergmin.scop3.inventarios.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;
import gob.osinergmin.scop3.inventarios.request.BuscarInventarioRequest;
import gob.osinergmin.scop3.inventarios.request.CierreInventarioRequest;
import gob.osinergmin.scop3.inventarios.service.InventarioLiquidoService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;

@RestController
@RequestMapping("api/inventario-liquido")
public class InventarioLiquidoController {

    private static final Logger logger = LogManager.getLogger(InventarioLiquidoController.class);

    @Autowired
    private InventarioLiquidoService service;

    @GetMapping("/buscar/fecha-creacion/{fecha}")
    public ResponseEntity<ApiResponse<List<InventarioLiquidoDTO>>> buscarPorFecha(@PathVariable String fecha) {
        logger.info("Inicio - buscarPorFecha con fecha: {}", fecha);
        
        try {
            List<InventarioLiquidoDTO> lista = service.buscarPorFechaInventario(fecha);
            
            // Crear respuesta exitosa
            ApiResponse<List<InventarioLiquidoDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                Constantes.RESULTADO_EXITO,
                Constantes.COD_EXITO_BUSQUEDA,
                lista
            );
            
            logger.info("Fin - buscarPorFecha. Registros encontrados: {}", lista.size());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Error en buscarPorFecha: {}", e.getMessage(), e);
            throw e;
        }
    }

    @PostMapping("/buscar/por-fecha-unidad")
    public ResponseEntity<ApiResponse<List<InventarioLiquidoDTO>>> buscarPorFechaYUniOpeId(
            @RequestBody BuscarInventarioRequest request) {
        
        logger.info("Inicio - buscarPorFechaYUniOpeId con fecha: {} y unidad: {}", 
                   request.getFecha(), request.getUniOpeId());
        
        try {
            List<InventarioLiquidoDTO> resultado = service.buscarPorFechaYUniOpeId(
                request.getFecha(), 
                request.getUniOpeId()
            );
            
            // Validar si hay resultados
            if (resultado.isEmpty()) {
                String mensaje = String.format("No se encontraron registros para la fecha %s y unidad %s", 
                    request.getFecha(), request.getUniOpeId());
                logger.warn(mensaje);
                throw new DataNotFoundException(mensaje);
            }
            
            // Crear respuesta exitosa
            ApiResponse<List<InventarioLiquidoDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Consulta exitosa",
                Constantes.COD_EXITO_BUSQUEDA,
                resultado
            );
            
            logger.info("Fin - buscarPorFechaYUniOpeId. Registros encontrados: {}", resultado.size());
            return ResponseEntity.ok(response);
            
        } catch (DataNotFoundException e) {
            logger.error("No se encontraron datos: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Error en buscarPorFechaYUniOpeId: {}", e.getMessage(), e);
            throw e;
        }
    }

    @PostMapping("/cerrar")
    public ResponseEntity<ApiResponse<Object>> cerrarInventario(@RequestBody CierreInventarioRequest request) {
        logger.info("Inicio - cerrarInventario con fecha: {} y unidad: {}", 
                   request.getFecha(), request.getUniOpeId());
        
        try {
            InventarioLiquido inventario = service.cerrarInventarioFecha(
                request.getFecha(), 
                request.getUniOpeId()
            );
            
            // Crear respuesta exitosa
            ApiResponse<Object> response = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Cierre de inventario exitoso",
                Constantes.COD_EXITO_ACTUALIZACION,
                null
            );
            
            logger.info("Fin - cerrarInventario. Inventario cerrado correctamente para fecha: {} y unidad: {}", 
                       request.getFecha(), request.getUniOpeId());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            logger.error("Error en cerrarInventario: {}", e.getMessage(), e);
            throw e;
        }
    }
}