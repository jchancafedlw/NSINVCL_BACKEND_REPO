package gob.osinergmin.scop3.inventarios.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import gob.osinergmin.scop3.inventarios.dto.DetalleInventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.mapper.DetalleInventarioLiquidoMapper;
import gob.osinergmin.scop3.inventarios.model.DetalleInventarioLiquido;
import gob.osinergmin.scop3.inventarios.repository.DetalleInventarioLiquidoRepository;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/detalle-inventario")
public class DetalleInventarioLiquidoController {

    private static final Logger logger = LogManager.getLogger(DetalleInventarioLiquidoController.class);
    private final DetalleInventarioLiquidoRepository repository;

    public DetalleInventarioLiquidoController(DetalleInventarioLiquidoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DetalleInventarioLiquidoDTO>> crear(
            @Valid @RequestBody DetalleInventarioLiquidoDTO dto) {
        logger.info("Creando detalle de inventario líquido");

        try {
            DetalleInventarioLiquido entidad = DetalleInventarioLiquidoMapper.toEntity(dto);
            DetalleInventarioLiquido guardado = repository.save(entidad);
            DetalleInventarioLiquidoDTO resultado = DetalleInventarioLiquidoMapper.toDto(guardado);

            ApiResponse<DetalleInventarioLiquidoDTO> response = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Detalle de inventario líquido creado exitosamente",
                Constantes.COD_EXITO_CREACION,
                resultado
            );

            logger.info("Detalle de inventario líquido creado exitosamente con ID: {}", guardado.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            logger.error("Error al crear detalle de inventario líquido", e);
            ApiResponse<DetalleInventarioLiquidoDTO> response = new ApiResponse<>(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Error interno del servidor",
                Constantes.COD_ERROR_INTERNO,
                null
            );
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}