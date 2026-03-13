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
public class InventarioLiquidoDTO {
    private Long cdgo;
    private Long uniOpeId;
    private Date fechaInventario;
    private Date fechaCierre;
    private String estado;
    private String usuarioCreador;
    private Date fechaCreacion;
    private String usuarioModificador;
    private Date fechaModificacion;
}
