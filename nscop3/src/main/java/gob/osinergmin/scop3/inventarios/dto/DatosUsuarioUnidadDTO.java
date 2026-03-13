package gob.osinergmin.scop3.inventarios.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DatosUsuarioUnidadDTO {
	private Long id;
    private String login;
    private String nombre;
    private String unidadOperativaId;
    private String unidadOperativa;
    private String direccion;
    private String codigoDgh;
    private String codigoOsinerg;
    private String tipoUsuario;
    private Long actividadId;
    private String actividad;
    private String ruc;
    private Long ubigeo;
    private String email;
    private String estadoRho;
    private String codigoActividad;
}