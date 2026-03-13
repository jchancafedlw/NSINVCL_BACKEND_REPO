package gob.osinergmin.scop3.inventarios.model;

import lombok.*;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "SCOP_INNTRIO_LIQUI_X_AGENTE_VW")
public class ScopInntrioLiquiXAgenteView {

    @Id
    @Column(name = "ID")
    private Long id;  
    
    @Column(name = "UNIOPE_ID")
    private Long uniopeId;

    @Column(name = "UNIOPE_PADRE_ID")
    private Long uniopePadreId;

    @Column(name = "FCHA_INVNTRIO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInventario;

    @Column(name = "FCHA_CRRE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCierre;

    @Column(name = "ESTDO")
    private String estado;

    @Column(name = "TIPO_PRODUCTO")
    private String tipoProducto;
    
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    
}
