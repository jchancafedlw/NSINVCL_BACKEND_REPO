package gob.osinergmin.scop3.inventarios.model;


import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "INVNTRIO_LQDO_M_TBL", schema = "SCOP")
public class InventarioLiquido {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "invntrio_seq")
    @SequenceGenerator(name = "invntrio_seq", sequenceName = "SCOP.INVNTRIOLQDO_SEQ", allocationSize = 1)
    @Column(name = "CDGO")
    private Long cdgo;

    @Column(name = "UNIOPE_ID", nullable = false)
    private Long uniOpeId;

    @Column(name = "FCHA_INVNTRIO")
    private Date fechaInventario;

    @Column(name = "FCHA_CRRE")
    private Date fechaCierre;

    @Column(name = "ESTDO", nullable = false)
    private String estado;

    @Column(name = "USRIO_CRDOR")
    private String usuarioCreador;

    @Column(name = "FCHA_CRCION")
    private Date fechaCreacion;

    @Column(name = "USRIO_MDFCDOR")
    private String usuarioModificador;

    @Column(name = "FCHA_MDFCCION")
    private Date fechaModificacion;

    // Getters y Setters
}