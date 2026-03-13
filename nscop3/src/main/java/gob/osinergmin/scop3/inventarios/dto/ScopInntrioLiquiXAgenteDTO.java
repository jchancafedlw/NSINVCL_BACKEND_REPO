package gob.osinergmin.scop3.inventarios.dto;

import lombok.Builder;
import lombok.Data;
import java.util.Date;

@Data
@Builder
public class ScopInntrioLiquiXAgenteDTO {
    private Long uniopeId;
    private Long uniopePadreId;
    private Date fechaInventario;
    private Date fechaCierre;
    private String estado;
    private String tipoProducto;
    private Date fechaCreacion;

}
