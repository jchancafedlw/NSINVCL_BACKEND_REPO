package gob.osinergmin.scop3.inventarios.model;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "SCOP_INVENTARIO_LIQUIDO_DET_VW")
public class InventarioLiquidoDetalleView {

    @Id
    @Column(name = "CODIGO_DETALLE")
    private Long codigo;

    @Column(name = "FECHA_INVENTARIO")
    private String fechaInventario;

    @Column(name = "FECHA_CIERRE")
    private String fechaCierre;

    @Column(name = "CODIGO_OSINERG_OPERADOR")
    private String codigoOsinergPlanta;

    @Column(name = "NOMBRE_OPERADOR")
    private String planta;

    @Column(name = "CODIGO_OSINERG_ALMACENADOR")
    private String codigoOsinergMayorista;

    @Column(name = "NOMBRE_ALMACENADOR")
    private String mayorista;

    @Column(name = "COD_ESTADO")
    private String codEstado;
    
    @Column(name = "ESTADO_INVENTARIO")
    private String estado;

    @Column(name = "CODIGO_PRODUCTO")
    private String codigoProducto;

    @Column(name = "DESCRIPCION_PRODUCTO")
    private String producto;

    @Column(name = "EXISTENCIA_OBSERVADA")
    private BigDecimal existencia_obs;

    @Column(name = "VOLUMEN_OBSERVADO")
    private BigDecimal volumen_obs;

    @Column(name = "ID_ALMACENADOR")
    private Long idAlmacenador;
    
    @Column(name = "ID_OPERADOR")
    private Long idOperador;
    
    @Column(name = "EXISTENCIA_CORREGIDA")
    private BigDecimal existencia_cor;

    @Column(name = "VOLUMEN_CORREGIDA")
    private BigDecimal volumen_cor;

}

