package gob.osinergmin.scop3.inventarios.dto;

import java.math.BigDecimal;

import lombok.*;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventarioLiquidoDetalleViewDTO {
    private Long codigo;
    private String fechaInventario;
    private String fechaCierre;
    private String codigoOsinergOperador;
    private String operador;
    private String codigoOsinergAlmacenador;
    private String almacenador;
    private String codEstado;
    private String estado;
    private String codigoProducto;
    private String producto;
    private BigDecimal existencia_obs;
    private BigDecimal volumen_obs;
    private BigDecimal existencia_cor;
    private BigDecimal volumen_cor;
}
