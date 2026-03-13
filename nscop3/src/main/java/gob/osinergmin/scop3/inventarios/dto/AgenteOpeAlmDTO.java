package gob.osinergmin.scop3.inventarios.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgenteOpeAlmDTO {

    private Long id;

    @NotNull(message = "uniOpeId es obligatorio")
    private Long uniOpeId;

    @NotNull(message = "activo es obligatorio")
    private Integer activo;
    
    @NotNull
    private Long uniOpePadreId;

    @NotNull(message = "tipoProducto es obligatorio")
    private Integer tipoProducto;

    @NotNull(message = "estado es obligatorio")
    private String estado;

    @NotBlank(message = "usuarioCreacion es obligatorio")
    private String usuarioCreacion;

    @NotBlank(message = "ipCreacion es obligatorio")
    private String ipCreacion;

    @NotNull(message = "fechaCreacion es obligatoria")
    private Date fechaCreacion;

    private String usuarioModificacion;
    private String ipModificacion;
    private Date fechaModificacion;
    
    private Long actividadCod;
    private String actividadDesc;
    private String razonSocial;
    private String codigoOsinerg;
}