package gob.osinergmin.scop3.inventarios.service;

import org.springframework.stereotype.Service;

import gob.osinergmin.scop3.inventarios.exception.UnauthorizedException;
import gob.osinergmin.scop3.inventarios.service.impl.AgenteOpeAlmServiceImpl;
import gob.osinergmin.scop3.inventarios.util.JwtUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class TokenService {

    private static final Logger logger = LogManager.getLogger(TokenService.class);

    public String validarYObtenerRol(String authHeader, String... rolesPermitidos) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            logger.warn("Token no enviado");
            throw new UnauthorizedException("Token no enviado");
        }

        String token = authHeader.substring(7);

        if (!JwtUtil.validarToken(token)) {
            logger.warn("Token invalido o expirado");
            throw new UnauthorizedException("Token inválido o expirado");
        }

        String rol = JwtUtil.obtenerRol(token);

        boolean tienePermiso = false;
        for (String rolPermitido : rolesPermitidos) {
            if (rol.equals(rolPermitido)) {
                tienePermiso = true;
                break;
            }
        }

        if (!tienePermiso) {
            logger.warn("El usuario no tiene los privilegios suficientes");
            throw new UnauthorizedException("El usuario no tiene los privilegios suficientes");
        }

        return rol;
    }
}

