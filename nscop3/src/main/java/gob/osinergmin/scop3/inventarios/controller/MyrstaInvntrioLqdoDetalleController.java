package gob.osinergmin.scop3.inventarios.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gob.osinergmin.scop3.inventarios.dto.MyrstaInvntrioLqdoDetalleDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.service.MyrstaInvntrioLqdoDetalleService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;

@RestController
@RequestMapping("api/myrsta-inventario")
public class MyrstaInvntrioLqdoDetalleController {

    private static final Logger logger = LogManager.getLogger(MyrstaInvntrioLqdoDetalleController.class);

    @Autowired
    private MyrstaInvntrioLqdoDetalleService service;

    @GetMapping("/buscar/por-myrsta/{id}")
    public ResponseEntity<ApiResponse<List<MyrstaInvntrioLqdoDetalleDTO>>> buscarPorMyrstaId(@PathVariable Long id) {
    	
        logger.info("Inicio - buscarPorMyrstaId");

        List<MyrstaInvntrioLqdoDetalleDTO> resultados = service.buscarPorMyrstaId(id);
        if (resultados.isEmpty()) {
            throw new DataNotFoundException("No se encontraron registros con MYRSTA_ID: " + id);
        }
        ApiResponse<List<MyrstaInvntrioLqdoDetalleDTO>> response = new ApiResponse<>(200, "Consulta exitosa", Constantes.COD_EXITO_BUSQUEDA, resultados);
        
        logger.info("Fin - buscarPorMyrstaId");

        return (resultados != null) ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }
}