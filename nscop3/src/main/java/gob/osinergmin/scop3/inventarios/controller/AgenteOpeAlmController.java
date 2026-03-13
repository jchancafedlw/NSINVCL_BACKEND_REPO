package gob.osinergmin.scop3.inventarios.controller;

import gob.osinergmin.scop3.inventarios.dto.AgenteOpeAlmDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.request.DesactivarAgenteRequest;
import gob.osinergmin.scop3.inventarios.request.RegistrarAgenteRequest;
import gob.osinergmin.scop3.inventarios.service.AgenteOpeAlmService;
import gob.osinergmin.scop3.inventarios.service.TokenService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import gob.osinergmin.scop3.inventarios.util.JwtUtil;
import jakarta.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agentes")
public class AgenteOpeAlmController {

	private static final Logger logger = LogManager.getLogger(AgenteOpeAlmController.class);
	private final AgenteOpeAlmService agenteService;
	
	public AgenteOpeAlmController(AgenteOpeAlmService agenteService) {
		this.agenteService = agenteService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<AgenteOpeAlmDTO>>> listarTodos() {

	    logger.info("Listando todos los agentes");


	    List<AgenteOpeAlmDTO> lista = agenteService.listarTodos();

	    ApiResponse<List<AgenteOpeAlmDTO>> response = new ApiResponse<>(
	            HttpStatus.OK.value(),
	            Constantes.RESULTADO_EXITO,
	            Constantes.COD_EXITO_BUSQUEDA,
	            lista
	    );

	    logger.info("Listado completo - {} agentes encontrados", lista.size());
	    return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<AgenteOpeAlmDTO>> obtenerPorId(@PathVariable Long id) {
		logger.info("Obteniendo agente por ID: {}", id);

		AgenteOpeAlmDTO dto = agenteService.obtenerPorId(id);
		if (dto == null) {
			throw new DataNotFoundException("No se encontro el agente con ID " + id);
		}

		ApiResponse<AgenteOpeAlmDTO> response = new ApiResponse<>(HttpStatus.OK.value(), Constantes.RESULTADO_EXITO,
				Constantes.COD_EXITO_BUSQUEDA, dto);

		logger.info("Agente obtenido exitosamente: {}", dto.getId());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/listar/{idUniOpePadre}")
	public ResponseEntity<ApiResponse<List<AgenteOpeAlmDTO>>> obtenerPorUniOpePadre(@PathVariable Long idUniOpePadre) {
		logger.info("Obteniendo agente por ID: {}", idUniOpePadre);

		List<AgenteOpeAlmDTO> dto = agenteService.obtenerAgentesPorIdUniOpePadre(idUniOpePadre);
		if (dto == null) {
			throw new DataNotFoundException("No se encontro el agente con ID " + idUniOpePadre);
		}

		ApiResponse<List<AgenteOpeAlmDTO>> response = new ApiResponse<>(HttpStatus.OK.value(),
				Constantes.RESULTADO_EXITO, Constantes.COD_EXITO_BUSQUEDA, dto);

		logger.info("Listado completo - {} agentes encontrados", dto.size());
		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<ApiResponse<AgenteOpeAlmDTO>> crear(@Valid @RequestBody AgenteOpeAlmDTO dto) {
		logger.info("Creando nuevo agente");

		AgenteOpeAlmDTO dtoAgente = agenteService.guardar(dto);
		ApiResponse<AgenteOpeAlmDTO> response = new ApiResponse<>(HttpStatus.CREATED.value(),
				"Agente creado exitosamente", Constantes.COD_EXITO_CREACION, dtoAgente);

		logger.info("Agente creado exitosamente con ID: {}", dtoAgente.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<AgenteOpeAlmDTO>> actualizar(@PathVariable Long id,
			@Valid @RequestBody AgenteOpeAlmDTO dto) {
		logger.info("Actualizando agente con ID: {}", id);

		dto.setId(id);
		AgenteOpeAlmDTO actualizado = agenteService.guardar(dto);
		ApiResponse<AgenteOpeAlmDTO> response = new ApiResponse<>(HttpStatus.OK.value(),
				"Agente actualizado exitosamente", Constantes.COD_EXITO_ACTUALIZACION, actualizado);

		logger.info("Agente actualizado exitosamente: {}", id);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
		logger.info("Eliminando agente con ID: {}", id);

		agenteService.eliminar(id);
		ApiResponse<Void> response = new ApiResponse<>(HttpStatus.OK.value(), "Agente eliminado exitosamente",
				Constantes.COD_EXITO_ELIMINACION, null);

		logger.info("Agente eliminado exitosamente: {}", id);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/desactivar")
	public ResponseEntity<ApiResponse<Void>> desactivarActivarAgente(@RequestBody DesactivarAgenteRequest request) {
		logger.info("Procesando cambio de estado para agente con ID: {}", request.getId());

		agenteService.desactivarActivarAgente(request);

		boolean esDesactivacion = request.getFlag() == 1;
		String mensaje = esDesactivacion ? "Agente desactivado exitosamente" : "Agente activado exitosamente";
		int codMensaje = esDesactivacion ? Constantes.COD_EXITO_DESACTIVADO : Constantes.COD_EXITO_ACTIVADO;

		logger.info("{}: {}", mensaje, request.getId());

		ApiResponse<Void> response = new ApiResponse<>(HttpStatus.OK.value(), mensaje, codMensaje, null);

		return ResponseEntity.ok(response);
	}

	@PostMapping("/registrar")
	public ResponseEntity<ApiResponse<AgenteOpeAlmDTO>> buscarYRegistrar(@RequestBody RegistrarAgenteRequest request) {
		logger.info("Buscando y registrando agente por codigo: {}", request.getCodOsinerg());

		AgenteOpeAlmDTO resultado = agenteService.buscarYRegistrar(request);

		// Verifica si el agente padre es null
		String mensaje = (request.getUniOpeId() == null) ? "Agente operador registrado exitosamente"
				: "Agente almacenador registrado exitosamente";

		ApiResponse<AgenteOpeAlmDTO> response = new ApiResponse<>(HttpStatus.OK.value(), mensaje,
				Constantes.COD_EXITO_CREACION, resultado);

		logger.info(mensaje + ": {}", resultado.getId());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/buscar/uniopeId/{uniOpeId}")
	public ResponseEntity<ApiResponse<AgenteOpeAlmDTO>> buscarAgentePorUniOpeId(@PathVariable Long uniOpeId) {
		logger.info("Buscando agente por UNI_OPE_ID: {}", uniOpeId);

		AgenteOpeAlmDTO dto = agenteService.buscarPorUniOpeId(uniOpeId);
		if (dto == null) {
			throw new DataNotFoundException("No se encontro el agente con UNI_OPE_ID " + uniOpeId);
		}

		ApiResponse<AgenteOpeAlmDTO> response = new ApiResponse<>(HttpStatus.OK.value(), Constantes.RESULTADO_EXITO,
				Constantes.COD_EXITO_BUSQUEDA, dto);

		logger.info("Agente encontrado por UNI_OPE_ID: {}", uniOpeId);
		return ResponseEntity.ok(response);
	}
}