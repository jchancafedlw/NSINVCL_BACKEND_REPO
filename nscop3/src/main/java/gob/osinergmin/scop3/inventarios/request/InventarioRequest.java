package gob.osinergmin.scop3.inventarios.request;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class InventarioRequest {
    private String fecha;      // formato esperado: dd-MM-yyyy
    private Long uniOpeId;
    private Long uniOpeIdPadre;
    private List<DetalleRequest> detalles;
    
    @Data
    public static class DetalleRequest {
        private Long productoId;
        private BigDecimal existenciaObs;
        private BigDecimal volumenObs;
        private BigDecimal existenciaCor;
        private BigDecimal volumenCor;
    }
}
    // Getters y Setters

