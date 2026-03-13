package gob.osinergmin.scop3.inventarios.request;

import lombok.Data;

@Data
public class CierreInventarioRequest {
    private String fecha; 
    private Long uniOpeId;
}
