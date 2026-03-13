package gob.osinergmin.scop3.inventarios.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SfhUnddesOprtvasDTO {
	private Long uniOpeId;
    private String codigoOsinerg;
    private String uniOpeTipo;
    private String nombreUnidad;
    private String direccion;
    private Long actividadId;
    private String descripcion;
    private String email;
}
