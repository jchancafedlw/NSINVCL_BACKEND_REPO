package gob.osinergmin.scop3.inventarios.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SfhFsclzdresDTO {
	
	private Long id;
    private String codigo;
    private String nombres;
    private String apellidos;
    private String email;
    private Long undadId;

}
