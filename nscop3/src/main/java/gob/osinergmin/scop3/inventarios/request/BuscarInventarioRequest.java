package gob.osinergmin.scop3.inventarios.request;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class BuscarInventarioRequest {
    private String fecha;      // formato esperado: dd-MM-yyyy
    private Long uniOpeId;
}
    // Getters y Setters

