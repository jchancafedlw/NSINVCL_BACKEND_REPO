package gob.osinergmin.scop3.inventarios.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleProductoLiquidoDTO {
    private Long id;
    private String codigo;
    private String descripcion;
    //private BigDecimal puoCanmax;
    private BigDecimal existenciaObs;
    private BigDecimal volumenObs;
    private BigDecimal existenciaCor;
    private BigDecimal volumenCor;
}