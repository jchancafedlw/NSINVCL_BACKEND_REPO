package gob.osinergmin.scop3.inventarios.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class Util {
    private static final String HEADER_X_FORWARDED_FOR = "X-Forwarded-For";
    private static final String SESSION_USUARIO = "usuario";
    private static final String ERROR_SESION_INVALIDA = "Sesion no válida o expirada";
    
	
 public static boolean isNumeric(String numero){
        try{
        	Long.parseLong(numero);
        }catch(Exception e){
        	return false;
        }
    	return true;
    }
    
 public static void validarSesion() {
     HttpServletRequest httpRequest = obtenerHttpRequest();
     HttpSession session = httpRequest.getSession(false);
     
     // Obtener IP para logging futuro
     String ip = httpRequest.getHeader(HEADER_X_FORWARDED_FOR);
     
     if (session == null || session.getAttribute(SESSION_USUARIO) == null) {
         throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ERROR_SESION_INVALIDA);
     }
 }

 public static HttpServletRequest obtenerHttpRequest() {
     ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
     if (attributes == null) {
         throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo obtener el contexto de la peticion");
     }
     return attributes.getRequest();
 }

 public static String obtenerUsuarioSistema() {
	    HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
	    HttpSession session = request.getSession(false);
	    if (session != null) {
	        Object usuario = session.getAttribute("p_usuario");
	        return usuario != null ? usuario.toString() : "sistema";
	    }
	    return "sistema"; // o lanza excepcion si prefieres
	}
 
 public static String obtenerIpSistema() {
	    HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
	    HttpSession session = request.getSession(false);
	    String ip = request.getHeader("X-Forwarded-For");

	    
	    if (session != null) {
	        Object usuario = session.getAttribute("IP");
	        return usuario != null ? usuario.toString() : "192.168.1.1";
	    }
	    return "sistema"; // o lanza excepcion si prefieres
	}
}
