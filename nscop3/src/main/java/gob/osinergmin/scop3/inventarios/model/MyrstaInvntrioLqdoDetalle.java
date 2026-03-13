package gob.osinergmin.scop3.inventarios.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "MYRSTA_INVNTRIO_LQDO_D_TBL", schema = "SCOP")
public class MyrstaInvntrioLqdoDetalle {
	
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myrsta_seq")
    @SequenceGenerator(name = "myrsta_seq", sequenceName = "SCOP.MYRSTAINVNTRIOLQDO_SEQ", allocationSize = 1)
    @Id
    @Column(name = "CDGO")
    private Long cdgo;

    @Column(name = "MYRSTA_ID", nullable = false)
    private Long myrstaId;

    @Column(name = "INVNTRIO_ID", nullable = false)
    private Long inventarioId;

    @Column(name = "USRIO_CRDOR")
    private String usuarioCreador;

    @Column(name = "FCHA_CRCION")
    private Date fechaCreacion;

    @Column(name = "USRIO_MDFCDOR")
    private String usuarioModificador;

    @Column(name = "FCHA_MDFCCION")
    private Date fechaModificacion;

    @Column(name = "ID_INVNTRIO_LQDO_OBSRVCION")
    private Long idInventarioLqdoObservacion;

    // Getters y Setters
}
