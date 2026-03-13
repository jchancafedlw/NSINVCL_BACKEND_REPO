package gob.osinergmin.scop3.inventarios.request;

import lombok.Data;

@Data
public class DesactivarAgenteRequest {
    private Long id; 
    private Long flag;
}