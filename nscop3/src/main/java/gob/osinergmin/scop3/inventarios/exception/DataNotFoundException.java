package gob.osinergmin.scop3.inventarios.exception;

public class DataNotFoundException extends RuntimeException{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DataNotFoundException(String mensaje) {
        super(mensaje);
    }
}
