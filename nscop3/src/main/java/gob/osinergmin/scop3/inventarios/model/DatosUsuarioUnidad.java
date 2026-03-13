package gob.osinergmin.scop3.inventarios.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "SCOP_DATOS_USUARIO_UNIDAD_VW")
public class DatosUsuarioUnidad {

    @Id
    @Column(name = "ID")
    private Long id;
    
    @Column(name = "LOGIN")
    private String login;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "UNIDADOPERATIVAID")
    private String unidadOperativaId;

    @Column(name = "UNIDADOPERATIVA")
    private String unidadOperativa;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "CODIGODGH")
    private String codigoDgh;

    @Column(name = "CODIGOOSINERG")
    private String codigoOsinerg;

    @Column(name = "TIPOUSUARIO")
    private String tipoUsuario;

    @Column(name = "ACTIVIDADID")
    private Long actividadId;

    @Column(name = "ACTIVIDAD")
    private String actividad;

    @Column(name = "RUC")
    private String ruc;

    @Column(name = "UBIGEO")
    private Long ubigeo;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ESTADORHO")
    private String estadoRho;

    @Column(name = "CODIGOACTIVIDAD")
    private String codigoActividad;
}
