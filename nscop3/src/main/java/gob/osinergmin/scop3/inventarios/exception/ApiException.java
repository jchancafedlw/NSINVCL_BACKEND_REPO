package gob.osinergmin.scop3.inventarios.exception;


import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ApiException {
    private LocalDateTime timestamp;
    private int statusCode;
    private String mensaje;
    private int resultCode;
    private List<CampoError> detalles;
    

    public ApiException(int statusCode, String mensaje, int resultCode, List<CampoError> detalles) {
        this.timestamp = LocalDateTime.now();
        this.statusCode = statusCode;
        this.mensaje = mensaje;
        this.resultCode = resultCode;
        this.detalles = detalles;
    }
}