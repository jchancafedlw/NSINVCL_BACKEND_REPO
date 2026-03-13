package gob.osinergmin.scop3.inventarios.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import gob.osinergmin.scop3.inventarios.dto.LoginDTO;

import gob.osinergmin.pvo.security.EncryptParameters;

import gob.osinergmin.scop3.inventarios.dto.DatosUsuarioUnidadDTO;
import gob.osinergmin.scop3.inventarios.dto.SegUsuarioDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.service.DatosUsuarioUnidadService;
import gob.osinergmin.scop3.inventarios.service.SegUsuarioService;
import gob.osinergmin.scop3.inventarios.util.ApiResponse;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import gob.osinergmin.scop3.inventarios.util.Util;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import gob.osinergmin.scop3.inventarios.util.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

//@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/usuarios")
public class AutenticacionUsuarioController {

	private static final Logger LOG = LoggerFactory.getLogger(AutenticacionUsuarioController.class);
	private static final Set<String> TIPOS_USUARIO_ESPECIALES = Set.of("A", "X", "U");

	private final DatosUsuarioUnidadService service;
	private final SegUsuarioService segUsuarioService;

	@Value("${clave.encriptacion}")
	private String claveEncriptacion;

	@Value("${url.front.end}")
	private String urlFront;

	public AutenticacionUsuarioController(DatosUsuarioUnidadService service, SegUsuarioService segUsuarioService) {
		this.service = service;
		this.segUsuarioService = segUsuarioService;
	}

	@GetMapping("/ping")
	public String ping() {
		return "pong";
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<DatosUsuarioUnidadDTO>>> listarTodos() {
		LOG.info("Listando todos los usuarios");

		List<DatosUsuarioUnidadDTO> lista = service.listarTodos();

		if (lista.isEmpty()) {
			LOG.info("No se encontraron usuarios");
			ApiResponse<List<DatosUsuarioUnidadDTO>> response = new ApiResponse<>(HttpStatus.NO_CONTENT.value(),
					"No hay usuarios registrados", Constantes.COD_EXITO_BUSQUEDA, lista);
			return ResponseEntity.ok(response);
		}

		LOG.info("Se encontraron {} usuarios", lista.size());
		ApiResponse<List<DatosUsuarioUnidadDTO>> response = new ApiResponse<>(HttpStatus.OK.value(),
				Constantes.RESULTADO_EXITO, Constantes.COD_EXITO_BUSQUEDA, lista);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{login}")
	public ResponseEntity<ApiResponse<DatosUsuarioUnidadDTO>> obtenerPorLogin(@PathVariable String login,
			HttpSession session) {
		LOG.info("Obteniendo usuario por login: {}", login);

		DatosUsuarioUnidadDTO usuario = (DatosUsuarioUnidadDTO) session.getAttribute("usuario");
		Optional<DatosUsuarioUnidadDTO> dtoOpt = null;
		if (usuario != null) {
			dtoOpt = service.obtenerPorLogin(usuario.getLogin());

		} else {
			dtoOpt = service.obtenerPorLogin(login);

		}

		if (dtoOpt.isEmpty()) {
			LOG.warn("No se encontro usuario con login: {}", login);
			throw new DataNotFoundException("No se encontro usuario con login: " + login);
		}

		LOG.info("Usuario encontrado: {}", login);
		ApiResponse<DatosUsuarioUnidadDTO> response = new ApiResponse<>(HttpStatus.OK.value(),
				Constantes.RESULTADO_EXITO, Constantes.COD_EXITO_BUSQUEDA, dtoOpt.get());
		return ResponseEntity.ok(response);
	}

	@PostMapping("/sesionRegistro")
	public RedirectView sesionRegistro(LoginDTO loginDTO, HttpServletRequest request, HttpSession session) {
		// obtenerSesionActiva(session);
		return procesarSesionYRedirigir(loginDTO, request, "registro");
	}

	@PostMapping("/sesionCierre")
	public RedirectView sesionCierre(LoginDTO loginDTO, HttpServletRequest request) {
		return procesarSesionYRedirigir(loginDTO, request, "cierre");
	}

	@PostMapping("/sesionAgentes")
	public RedirectView sesionAgentes(LoginDTO loginDTO, HttpServletRequest request) {
		return procesarSesionYRedirigir(loginDTO, request, "agentes");
	}

	@PostMapping("/sesionConsulta")
	public RedirectView sesionCompradores(LoginDTO loginDTO, HttpServletRequest request) {
		return procesarSesionYRedirigir(loginDTO, request, "consulta");
	}

	private RedirectView procesarSesionYRedirigir(LoginDTO loginDTO, HttpServletRequest request, String rutaAngular) {
		try {
			String nuevoLogin = loginDTO.getP_usuario();
			String taotlus = loginDTO.getTaotlus();

			if (nuevoLogin == null || nuevoLogin.isBlank()) {
				return new RedirectView(urlFront + "/no-autorizado");
			}

			LOG.info("Iniciando sesion para usuario: {}", nuevoLogin);

			HttpSession session = gestionarSesion(request, nuevoLogin);
			String loginFinal = procesarEncriptacion(request, nuevoLogin, taotlus);
			DatosUsuarioUnidadDTO usuarioDto = obtenerDatosUsuario(loginFinal);
			configurarSesion(session, request, usuarioDto, taotlus);
			LOG.info("configurarSesion realizada: {}", nuevoLogin);

			// Determinar el rol según permisos
			String permisos = loginDTO.getP_permisos(); 
			String rol = determinarRol(permisos);

			LOG.info("Rol asignado: {}", rol);

			// Generar token con rol
			String tokenJwt = JwtUtil.generarToken(nuevoLogin, rol);

			String urlRedireccion = urlFront + "/" + rutaAngular + "?token=" + tokenJwt + "&idUniOpe="
					+ usuarioDto.getUnidadOperativaId() + "&codOdi=" + usuarioDto.getCodigoOsinerg()
					+ "&regOsi=" + usuarioDto.getCodigoDgh();
			return new RedirectView(urlRedireccion);

		} catch (DataNotFoundException e) {
			LOG.warn("Usuario no encontrado: {}", e.getMessage());
			return new RedirectView(urlFront + "/no-autorizado");
		} catch (Exception e) {
			LOG.error("Error general en sesion", e);
			return new RedirectView(urlFront + "/no-autorizado");
		}
	}

	private String determinarRol(String permisosStr) {
		if (permisosStr == null || permisosStr.isBlank()) {
			return Constantes.ROL_ESPECIALISTA_OSINERGMIN; 
		}
		List<String> permisos = List.of(permisosStr.split(","));
		if (permisos.containsAll(Constantes.PERMISOS_COMPLETOS)) {
			return Constantes.ROL_AGENTE_FISCALIZADO;
		}
		if (permisos.equals(Constantes.PERMISO_SOLO_CONSULTA)) {
			return Constantes.ROL_ESPECIALISTA_OSINERGMIN;
		}
		return Constantes.ROL_ESPECIALISTA_OSINERGMIN; 
	}

	@PostMapping("/obtener-sesion")
	public ResponseEntity<ApiResponse<Map<String, Object>>> obtenerSesion(@RequestBody LoginDTO loginDTO,
	                                                                      HttpServletRequest request) {
	    try {
	        String nuevoLogin = loginDTO.getP_usuario();
	        String taotlus = loginDTO.getTaotlus();

	        if (nuevoLogin == null || nuevoLogin.isBlank()) {
	            return ResponseEntity.badRequest()
	                    .body(new ApiResponse<>(400, "Falta usuario en body", Constantes.COD_ERROR_INTERNO, null));
	        }

	        LOG.info("Iniciando sesion para usuario: {}", nuevoLogin);

	        // Gestionar sesion
	        HttpSession session = gestionarSesion(request, nuevoLogin);
	        String loginFinal = procesarEncriptacion(request, nuevoLogin, taotlus);

	        // Obtener datos del usuario
	        DatosUsuarioUnidadDTO usuarioDto = obtenerDatosUsuario(loginFinal);

	        // Configurar sesion
	        configurarSesion(session, request, usuarioDto, taotlus);

	        LOG.info("Sesion creada correctamente para: {}", nuevoLogin);

	        // Determinar el rol según permisos
	        String permisos = loginDTO.getP_permisos();
	        String rol = determinarRol(permisos);

	        // Generar token JWT
	        String tokenJwt = JwtUtil.generarToken(nuevoLogin, rol);

	        // Preparar respuesta con token y datos de usuario
	        Map<String, Object> responseBody = new HashMap<>();
	        responseBody.put("token", tokenJwt);
	        responseBody.put("usuario", usuarioDto);

	        return ResponseEntity.ok(
	                new ApiResponse<>(200, Constantes.RESULTADO_EXITO, Constantes.OK_SESION_CREADA, responseBody)
	        );

	    } catch (DataNotFoundException e) {
	        LOG.warn("Usuario no encontrado: {}", e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ApiResponse<>(404, e.getMessage(), Constantes.ERROR_USUARIO_NO_ENCONTRADO, null));
	    } catch (Exception e) {
	        LOG.error("Error en obtenerSesion", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(500, "Error interno del servidor", Constantes.COD_ERROR_INTERNO, null));
	    }
	}


	@GetMapping("/session")
	public ResponseEntity<ApiResponse<DatosUsuarioUnidadDTO>> obtenerSesionActiva(
			@RequestHeader(name = "Authorization", required = false) String authHeader) {

		LOG.info("Validando sesion por token JWT");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			LOG.warn("Token no enviado");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(401, "Token no enviado", Constantes.ERROR_USUARIO_NO_ENCONTRADO, null));
		}

		String token = authHeader.substring(7);
		LOG.info("token :" + token);

		try {
			if (!JwtUtil.validarToken(token)) {
				LOG.warn("Token invalido o expirado");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(401,
						"Token invalido o expirado", Constantes.ERROR_USUARIO_NO_ENCONTRADO, null));
			}

			String username = JwtUtil.obtenerUsuario(token);
			String rol = JwtUtil.obtenerRol(token);

			DatosUsuarioUnidadDTO usuario = obtenerDatosUsuario(username);

			LOG.info("Token valido para usuario: {}", username);
			return ResponseEntity
					.ok(new ApiResponse<>(200, Constantes.RESULTADO_EXITO, Constantes.OK_SESION_CREADA, usuario));

		} catch (Exception e) {
			LOG.error("Error al validar token", e);
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
					new ApiResponse<>(401, "Error al validar token", Constantes.ERROR_USUARIO_NO_ENCONTRADO, null));
		}
	}

	// Métodos privados para mejor organizacion

	private HttpSession gestionarSesion(HttpServletRequest request, String nuevoLogin) {
		HttpSession session = request.getSession(false);
		String viejoLogin = session != null ? (String) session.getAttribute("p_usuario") : null;

		if (viejoLogin != null && !viejoLogin.equalsIgnoreCase(nuevoLogin)) {
			LOG.info("Usuario cambio de {} a {}, invalidando sesion previa", viejoLogin, nuevoLogin);
			session.invalidate();
			session = request.getSession(true);
		} else if (session == null) {
			session = request.getSession(true);
		}

		return session;
	}

	private String procesarEncriptacion(HttpServletRequest request, String nuevoLogin, String taotlus) {
		if (taotlus != null && Util.isNumeric(taotlus)) {
			try {
				EncryptParameters encrypt = new EncryptParameters(claveEncriptacion);
				String paramKasutaja = request.getParameter("kasutaja");

				if (paramKasutaja != null && !paramKasutaja.isEmpty()) {
					String userDesencriptado = encrypt.decryptLevel02(paramKasutaja);
					if (userDesencriptado != null && !userDesencriptado.isEmpty()) {
						return userDesencriptado;
					}
				}
			} catch (Exception e) {
				LOG.error("Error al desencriptar 'kasutaja'", e);
			}
		}
		return nuevoLogin;
	}

	private DatosUsuarioUnidadDTO obtenerDatosUsuario(String login) {
		Optional<SegUsuarioDTO> segUsuarioOpt = segUsuarioService.obtenerPorLogin(login);
		if (segUsuarioOpt.isEmpty()) {
			throw new DataNotFoundException("No se encontro el usuario con login " + login);
		}

		SegUsuarioDTO segUsuario = segUsuarioOpt.get();
		String tipoUsuario = segUsuario.getTipoUsuario();

		if (TIPOS_USUARIO_ESPECIALES.contains(tipoUsuario)) {
			return crearUsuarioMinimo(segUsuario);
		} else {
			return service.obtenerPorLogin(login)
					.orElseThrow(() -> new DataNotFoundException("No hay datos de unidad para " + login));
		}
	}

	private DatosUsuarioUnidadDTO crearUsuarioMinimo(SegUsuarioDTO segUsuario) {
		DatosUsuarioUnidadDTO usuario = new DatosUsuarioUnidadDTO();
		usuario.setLogin(segUsuario.getLogin());
		usuario.setNombre(segUsuario.getNombre());
		usuario.setTipoUsuario(segUsuario.getTipoUsuario());
		return usuario;
	}

	private void configurarSesion(HttpSession session, HttpServletRequest request, DatosUsuarioUnidadDTO usuarioDto,
			String taotlus) {
		session.setAttribute("p_usuario", usuarioDto.getLogin());
		session.setAttribute("taotlus", taotlus);
		session.setAttribute("usuario", usuarioDto);

		// Registrar IP del cliente
		String ip = obtenerIpCliente(request);
		session.setAttribute("IP", ip);

		LOG.debug("Sesion configurada - Usuario: {}, IP: {}", usuarioDto.getLogin(), ip);
	}

	private String obtenerIpCliente(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null || ip.isBlank()) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}

}