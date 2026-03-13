package gob.osinergmin.scop3.inventarios.exception;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.exc.MismatchedInputException;

import gob.osinergmin.scop3.inventarios.util.Constantes;

@ControllerAdvice
public class GlobalExceptionHandler {
	
    private static final Logger logger = LogManager.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<ApiException> manejarRecursoNoEncontrado(DataNotFoundException ex) {
        logger.error("Error - DataNotFoundException: {}", ex.getMessage());

        ApiException apiError = new ApiException(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                Constantes.COD_NO_ENCONTRADO,
                List.of(new CampoError("error", "El recurso solicitado no fue encontrado"))
        );
        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiException> manejarErroresGenerales(Exception ex) {
        logger.error("Error inesperado: ", ex);

        ApiException apiError = new ApiException(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Error interno del servidor",
                Constantes.COD_ERROR_INTERNO,
                List.of(new CampoError("error", ex.getMessage()))
        );
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiException> handleResponseStatus(ResponseStatusException ex) {
        //List<ApiException> detalles = new ArrayList<>();
       // detalles.add(new ErrorDetalle("error", ex.getStatusCode() + " \"" + ex.getReason() + "\""));

        ApiException error = new ApiException(
                HttpStatus.UNAUTHORIZED.value(),
                "Sesion no valida o expirada",
                Constantes.ERROR_USUARIO_NO_ENCONTRADO,
                List.of(new CampoError("error", ex.getMessage()))
        );

        return new ResponseEntity<>(error, ex.getStatusCode());
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiException> manejarErroresDeValidacion(MethodArgumentNotValidException ex) {
    	
        logger.error("Error - Validacion de campos: {}", ex.getMessage());

        List<CampoError> errores = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new CampoError(error.getField(), error.getDefaultMessage()))
                .collect(Collectors.toList());

        ApiException apiError = new ApiException(400, "Error de validacion",Constantes.COD_ERROR_BAD_REQUEST, errores);
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiException> manejarJsonMalFormado(HttpMessageNotReadableException ex) {
    	
        logger.error("Error - Validacion de campos: {}", ex.getMessage());

        Throwable causa = ex.getMostSpecificCause();
        String campo = null;

        if (causa instanceof MismatchedInputException) {
            MismatchedInputException mie = (MismatchedInputException) causa;

            // Extrae el nombre del campo, si existe
            if (!mie.getPath().isEmpty()) {
                campo = mie.getPath().get(0).getFieldName(); // ← aquí está el campo real
            }
        }

        // Si no se pudo extraer el campo, intenta extraer posicion
        if (campo == null) {
            campo = extraerLineaColumna(causa.getMessage());
        }

        CampoError error = new CampoError(campo != null ? campo : "json", causa.getMessage());

        ApiException apiError = new ApiException(
            HttpStatus.BAD_REQUEST.value(),
            "Error al procesar el JSON",
            Constantes.COD_ERROR_BAD_REQUEST,
            List.of(error)
        );

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(DuplicateEntityException.class)
    public ResponseEntity<ApiException> handleDuplicateEntityException(DuplicateEntityException ex) {
    	
    	
    	 ApiException apiError = new ApiException(
                 HttpStatus.CONFLICT.value(),
                 ex.getMessage(),
                 Constantes.COD_YA_EXISTE,
                 List.of(new CampoError("error", "El recurso solicitado ya existe"))
         );
         return new ResponseEntity<>(apiError, HttpStatus.CONFLICT);
         
    }
    
    
    private String extraerLineaColumna(String mensaje) {
        int lineIndex = mensaje.indexOf("line:");
        int colIndex = mensaje.indexOf("column:");

        if (lineIndex != -1 && colIndex != -1) {
            String linea = mensaje.substring(lineIndex + 5, mensaje.indexOf(",", lineIndex)).trim();
            String columna = mensaje.substring(colIndex + 7).split("[^0-9]")[0].trim();
            return "posicion: línea " + linea + ", columna " + columna;
        }
        return null;
    }


}


