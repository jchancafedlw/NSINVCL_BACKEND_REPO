package gob.osinergmin.scop3.inventarios.util;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import gob.osinergmin.scop3.inventarios.exception.UnauthorizedException;
import gob.osinergmin.scop3.inventarios.service.TokenService;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private TokenService tokenService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");
		String path = request.getRequestURI();

		try {
			if (path.endsWith("/inventario-detalle/consulta")
			        || path.endsWith("/api/agentes")
			        || path.endsWith("/usuarios/session")
			        || path.contains("/agentes/listar")) {

			    tokenService.validarYObtenerRol(
			        authHeader,
			        Constantes.ROL_AGENTE_FISCALIZADO,
			        Constantes.ROL_ESPECIALISTA_OSINERGMIN
			    );

			} else {
			    tokenService.validarYObtenerRol(authHeader, Constantes.ROL_AGENTE_FISCALIZADO);
			}
			filterChain.doFilter(request, response);
		} catch (UnauthorizedException ex) {
			response.setStatus(HttpStatus.UNAUTHORIZED.value());
			response.setContentType("application/json");
			response.getWriter().write("{\"mensaje\": \"" + ex.getMessage() + "\"}");
		}
	}

	private static final List<String> EXCLUDE_URLS = Arrays.asList("/obtener-sesion", "/sesionCierre",
			"/sesionRegistro", "/sesionConsulta", "/sesionAgentes");

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		String path = request.getServletPath();
		// Excluir el endpoint de login para que no requiera token
		return EXCLUDE_URLS.stream().anyMatch(path::endsWith);
	}
}
