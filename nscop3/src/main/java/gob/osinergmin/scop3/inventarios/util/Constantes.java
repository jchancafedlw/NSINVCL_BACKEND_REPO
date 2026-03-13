package gob.osinergmin.scop3.inventarios.util;

import java.util.List;

public class Constantes {
    public static final String ESTADO_ACTIVO = "A";
    public static final String ESTADO_INACTIVO = "I";
    public static final int AGENTE_ACTIVO = 1;
    public static final int AGENTE_DESACTIVO = 0;
    public static final String RESULTADO_EXITO = "Resultado exitoso";
    
    
    // Codigos de éxito
    public static final int COD_EXITO_CREACION     = 100;
    public static final int COD_EXITO_BUSQUEDA     = 101;
    public static final int COD_EXITO_ACTUALIZACION = 102;
    public static final int COD_EXITO_ELIMINACION   = 103;
    public static final int COD_EXITO_DESACTIVADO   = 104;
	public static final int COD_EXITO_ACTIVADO 		= 105;


    // Codigos de error controlado
    public static final int COD_YA_EXISTE       = 200;
    public static final int COD_NO_ENCONTRADO   = 201;
    public static final int COD_ERROR_VALIDACION = 202;

    // Codigos de Session
    public static final int OK_SESION_CREADA = 400;
    public static final int ERROR_USUARIO_NO_ENCONTRADO = 401;
    
    // Codigos de error técnico
    public static final int COD_ERROR_INTERNO   = 500;
    public static final int COD_ERROR_BAD_REQUEST   = 501;
    
	public static final String COD_NO_PRESENTADO 		= "01";
	public static final String COD_PRESENTADO 		= "02";

    public static final String ROL_AGENTE_FISCALIZADO = "ROLE_AGENTE_FISCALIZADO";
    public static final String ROL_ESPECIALISTA_OSINERGMIN = "ROLE_ESPECIALISTA_OSINERGMIN";

    public static final List<String> PERMISOS_COMPLETOS = List.of(
        "Insertar", "Eliminar", "Exportar", "Modificar", "Consultar", "Update"
    );

    public static final List<String> PERMISO_SOLO_CONSULTA = List.of("Consultar");
    
    public static long CODIGO_UNIDAD_USPR = 21504;
}
