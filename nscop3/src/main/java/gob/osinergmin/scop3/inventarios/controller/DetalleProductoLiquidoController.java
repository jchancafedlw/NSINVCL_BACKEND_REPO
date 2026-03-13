package gob.osinergmin.scop3.inventarios.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gob.osinergmin.scop3.inventarios.dto.DetalleProductoLiquidoDTO;
import gob.osinergmin.scop3.inventarios.request.BuscarInventarioRequest;
import gob.osinergmin.scop3.inventarios.request.DetalleProductoRequest;
import gob.osinergmin.scop3.inventarios.request.InventarioRequest;
import gob.osinergmin.scop3.inventarios.service.DetalleProductoLiquidoService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;

@RestController
@RequestMapping("/api/detalle-producto")
public class DetalleProductoLiquidoController {
	
    private static final Logger logger = LogManager.getLogger(DetalleProductoLiquidoController.class);

    @Autowired
    private DetalleProductoLiquidoService service;

    @PostMapping("/buscar")
    public ResponseEntity<ApiResponse<List<DetalleProductoLiquidoDTO>>> buscar(@RequestBody DetalleProductoRequest request) {

        logger.info("Inicio - buscar con fecha: {}", request.getFecha());

        List<DetalleProductoLiquidoDTO> lista = service.obtenerDetalle(request);

        ApiResponse<List<DetalleProductoLiquidoDTO>> response = new ApiResponse<>(
                200,
                "Consulta exitosa",
                Constantes.COD_EXITO_BUSQUEDA,
                lista
        );
        logger.info("Fin - buscar");

        return ResponseEntity.ok(response);
    }
    
   
    @PostMapping("/registrar")
    public ResponseEntity<ApiResponse<List<DetalleProductoLiquidoDTO>>> registrar(@RequestBody InventarioRequest request) {
    	
        logger.info("Inicio - registrar detalle producto");

        service.registrarInventarioCompleto(request);
        
        ApiResponse<List<DetalleProductoLiquidoDTO>> response = new ApiResponse<>(
        		201,
                "Registro exitoso",
                Constantes.COD_EXITO_CREACION,
                null
        );
        logger.info("Fin - registrar detalle producto");

        return ResponseEntity.status(201).body(response);
       
    }
    
    @PutMapping("/actualizar")
    public ResponseEntity<ApiResponse<List<DetalleProductoLiquidoDTO>>> actualizar(@RequestBody InventarioRequest request) {
    	
        logger.info("Inicio - actualizar detalle producto");

        service.actualizarInventarioCompleto(request);
        
        ApiResponse<List<DetalleProductoLiquidoDTO>> response = new ApiResponse<>(
        		201,
                "Actualizacion exitosa",
                Constantes.COD_EXITO_ACTUALIZACION,
                null
        );
        logger.info("Fin - actualizar detalle producto");

        return ResponseEntity.status(201).body(response);
    }


}