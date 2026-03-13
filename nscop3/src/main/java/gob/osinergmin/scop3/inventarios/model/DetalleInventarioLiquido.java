package gob.osinergmin.scop3.inventarios.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "DTLLE_INVNTRIO_LQDO_D_TBL")
public class DetalleInventarioLiquido {
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "detalle_seq")
    @SequenceGenerator(name = "detalle_seq", sequenceName = "SCOP.DTLLEINVNTRIOLQDO_SEQ", allocationSize = 1)
    @Id
    @Column(name = "CDGO")
    private Long id;

    @Column(name = "PRDCTO_ID", nullable = false)
    private Long productoId;

    @Column(name = "MYRSTA_INVNTRIO_ID", nullable = false)
    private Long myrstaInventarioId;

    @Column(name = "EXSTNCIA", nullable = false)
    private BigDecimal existencia;

    @Column(name = "VLMEN", nullable = false)
    private BigDecimal volumen;

    @Column(name = "EXSTNCIA_COR")
    private BigDecimal existenciaCorregida;

    @Column(name = "VLMEN_COR")
    private BigDecimal volumenCorregido;

    // Getters y Setters
}
