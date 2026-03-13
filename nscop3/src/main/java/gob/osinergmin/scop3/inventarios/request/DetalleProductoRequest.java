package gob.osinergmin.scop3.inventarios.request;

import lombok.Data;

@Data
public class DetalleProductoRequest {
	String fecha;
	String uniOpeId;
	String uniOpeIdPadre;
}
