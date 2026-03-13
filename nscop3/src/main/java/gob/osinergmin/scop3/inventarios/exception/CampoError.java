package gob.osinergmin.scop3.inventarios.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CampoError {
    private String campo;
    private String mensaje;
}