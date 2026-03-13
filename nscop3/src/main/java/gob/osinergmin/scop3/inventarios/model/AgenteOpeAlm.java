package gob.osinergmin.scop3.inventarios.model;



import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "SCOP_AGENTES_OPE_ALM")
public class AgenteOpeAlm {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_agente")
	@SequenceGenerator(name = "seq_agente", sequenceName = "SCOP_AGENTES_OPE_ALM_SEQ", allocationSize = 1)
	@Column(name = "ID", updatable = false, nullable = false)
    private Long id;

    @Column(name = "UNIOPE_ID", nullable = false)
    private Long uniOpeId;

    @Column(name = "ACTIVO")
    private Integer activo;

    @Column(name = "UNIOPE_PADRE_ID")
    private Long uniOpePadreId;

    @Column(name = "TIPO_PRODUCTO", nullable = false)
    private Integer tipoProducto;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    @Column(name = "USUARIO_CREACION", nullable = false, length = 50)
    private String usuarioCreacion;

    @Column(name = "IP_CREACION", nullable = false, length = 20)
    private String ipCreacion;

    @Column(name = "FECHA_CREACION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "IP_MODIFICACION", length = 20)
    private String ipModificacion;

    @Column(name = "FECHA_MODIFICACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModificacion;
}