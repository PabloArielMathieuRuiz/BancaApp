package excepciones;

public class UsuarioBloqueadoException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UsuarioBloqueadoException(String mensaje) { super(mensaje); }
}
