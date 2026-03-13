package gob.osinergmin.scop3.inventarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.service.SfhUnddesOprtvasService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
@RequestMapping("/api/unidades-operativa")
public class SfhUnddesOprtvasController {

    private static final Logger logger = LogManager.getLogger(SfhUnddesOprtvasController.class);

    @Autowired
    private SfhUnddesOprtvasService service;

    @GetMapping("/buscar/{codigo}")
    public ResponseEntity<ApiResponse<SfhUnddesOprtvasDTO>> buscarPorCodigo(@PathVariable String codigo) {
        logger.info("Inicio - buscarPorCodigo con codigo: {}", codigo);
        
        try {
            SfhUnddesOprtvasDTO dto = service.buscarPorCodigoOsinerg(codigo);
            
            if (dto == null) {
                String mensaje = "Codigo OSINERG no encontrado: " + codigo;
                logger.warn(mensaje);
                throw new DataNotFoundException(mensaje);
            }
            
            ApiResponse<SfhUnddesOprtvasDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                Constantes.RESULTADO_EXITO,
                Constantes.COD_EXITO_BUSQUEDA,
                dto
            );
            
            logger.info("Fin - buscarPorCodigo. Codigo encontrado: {}", codigo);
            return ResponseEntity.ok(response);
            
        } catch (DataNotFoundException e) {
            logger.error("Codigo no encontrado: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Error en buscarPorCodigo: {}", e.getMessage(), e);
            throw e;
        }
    }

    @GetMapping("/buscar/uniopeId/{uniOpeId}")
    public ResponseEntity<ApiResponse<SfhUnddesOprtvasDTO>> buscarPorUniOpeId(@PathVariable Long uniOpeId) {
        logger.info("Inicio - buscarPorUniOpeId con ID: {}", uniOpeId);
        
        try {
            SfhUnddesOprtvasDTO dto = service.buscarPorUniOpeId(uniOpeId);
            
            if (dto == null) {
                String mensaje = "ID de Unidad Operativa no encontrado: " + uniOpeId;
                logger.warn(mensaje);
                throw new DataNotFoundException(mensaje);
            }
            
            ApiResponse<SfhUnddesOprtvasDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                Constantes.RESULTADO_EXITO,
                Constantes.COD_EXITO_BUSQUEDA,
                dto
            );
            
            logger.info("Fin - buscarPorUniOpeId. ID encontrado: {}", uniOpeId);
            return ResponseEntity.ok(response);
            
        } catch (DataNotFoundException e) {
            logger.error("ID no encontrado: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Error en buscarPorUniOpeId: {}", e.getMessage(), e);
            throw e;
        }
    }
}