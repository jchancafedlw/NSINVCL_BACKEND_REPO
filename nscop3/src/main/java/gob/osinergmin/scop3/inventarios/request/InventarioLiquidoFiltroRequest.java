package gob.osinergmin.scop3.inventarios.request;

import lombok.Data;

@Data
public class InventarioLiquidoFiltroRequest {
    private Long idAlmacenador;
    private Long idOperador;
    private String codEstado;
    private String fechaDesde; // "dd-MM-yyyy"
    private String fechaHasta;   // formato: dd-MM-yyyy
}