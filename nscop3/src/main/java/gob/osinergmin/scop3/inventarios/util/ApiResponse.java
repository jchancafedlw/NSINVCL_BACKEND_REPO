package gob.osinergmin.scop3.inventarios.util;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {
    private LocalDateTime timestamp;
    private int statusCode;
    private String mensaje;
    private int resultCode;
    private T data;

    public ApiResponse(int statusCode, String mensaje, int resultCode, T data) {
        this.timestamp = LocalDateTime.now();
        this.statusCode = statusCode;
        this.mensaje = mensaje;
        this.resultCode =resultCode;
        this.data = data;
    }
}