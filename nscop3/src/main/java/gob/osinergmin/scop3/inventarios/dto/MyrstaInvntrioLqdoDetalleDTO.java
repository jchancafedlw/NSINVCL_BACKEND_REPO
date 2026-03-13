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
public class MyrstaInvntrioLqdoDetalleDTO {
    private Long cdgo;
    private Long myrstaId;
    private Long inventarioId;
    private String usuarioCreador;
    private Date fechaCreacion;
    private String usuarioModificador;
    private Date fechaModificacion;
    private Long idInventarioLqdoObservacion;
}
