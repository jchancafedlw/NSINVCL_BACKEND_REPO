package gob.osinergmin.scop3.inventarios.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "SCOP_UNDDES_OPRTVAS_VW")
public class SfhUnddesOprtvas {

    @Id
    @Column(name = "UNIOPE_ID")
    private Long uniOpeId;

    @Column(name = "CODIGO_OSINERG")
    private String codigoOsinerg;

    @Column(name = "UNIOPE_TIPO")
    private String uniOpeTipo;

    @Column(name = "NMBRE_UNDAD")
    private String nombreUnidad;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "ACTIVIDAD_ID")
    private Long actividadId;

    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "EMAIL")
    private String email;
    
}
