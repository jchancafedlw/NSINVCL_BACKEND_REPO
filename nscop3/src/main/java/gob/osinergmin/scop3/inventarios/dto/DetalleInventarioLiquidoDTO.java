package gob.osinergmin.scop3.inventarios.dto;

import java.math.BigDecimal;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleInventarioLiquidoDTO {
    private Long id;
    private Long productoId;
    private Long myrstaInventarioId;
    private BigDecimal existencia;
    private BigDecimal volumen;
    private BigDecimal existenciaCorregida;
    private BigDecimal volumenCorregido;
}
