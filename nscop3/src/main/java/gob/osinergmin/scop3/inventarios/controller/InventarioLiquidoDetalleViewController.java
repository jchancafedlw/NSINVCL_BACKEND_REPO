package gob.osinergmin.scop3.inventarios.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDetalleViewDTO;
import gob.osinergmin.scop3.inventarios.request.InventarioLiquidoFiltroRequest;
import gob.osinergmin.scop3.inventarios.service.InventarioLiquidoDetalleViewService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;

@RestController
@RequestMapping("/api/inventario-detalle")
public class InventarioLiquidoDetalleViewController {
	
    private static final Logger logger = LogManager.getLogger(InventarioLiquidoDetalleViewController.class);

    @Autowired
    private InventarioLiquidoDetalleViewService service;
	

    @GetMapping
    public ResponseEntity<ApiResponse<List<InventarioLiquidoDetalleViewDTO>>> buscarTodos() {
        logger.info("Inicio - buscarTodos");

        List<InventarioLiquidoDetalleViewDTO> lista = service.buscarTodos();
        
        logger.info("Fin - buscarTodos");

        return ResponseEntity.ok(new ApiResponse<>(200, "Consulta exitosa", Constantes.COD_EXITO_BUSQUEDA,lista));
    }

    @PostMapping("/consulta")
    public ResponseEntity<ApiResponse<List<InventarioLiquidoDetalleViewDTO>>> buscarPorFiltros(@RequestBody InventarioLiquidoFiltroRequest request) {
        logger.info("Inicio - buscarPorFiltros");

        List<InventarioLiquidoDetalleViewDTO> lista = service.buscarPorFiltros(request);
        logger.info("Inicio - buscarPorFiltros");

        return ResponseEntity.ok(new ApiResponse<>(200, "Consulta exitosa",Constantes.COD_EXITO_BUSQUEDA, lista));
    }
}
