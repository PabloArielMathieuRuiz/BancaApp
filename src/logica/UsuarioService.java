package logica;

import modelo.Usuario;
import persistencia.UsuarioDao;
import modelo.Cuenta;
public class UsuarioService {	
	
	Cuenta cuenta;
	private UsuarioDao usuarioDao;
	private int maxIntentos = 3;
	
	public UsuarioService(){
		
		cuenta = new Cuenta();
		
		usuarioDao = new UsuarioDao();
	}

	/**
	 * Actualiza el contador de intentos fallidos de inicio de sesión y el estado de la cuenta.
	 * 
	 * Se utiliza principalmente para bloquear cuentas tras múltiples intentos fallidos 
	 * o resetear el contador tras un acceso exitoso.
	 * 
	 *
	 * @param usuario Objeto usuario que contiene los nuevos valores de intentos y estado.
	 */
	
	public String inicioSesion(String email, String password) {
        // 1. Buscamos al usuario
        Usuario user = usuarioDao.buscarPorEmail(email); 

        if (user == null) return "Usuario no existe";

        // 2. miramos si esta bloqueado
        if ("BLOQUEADO".equals(user.getEstadoCuenta())) {
            return "Cuenta bloqueada por seguridad.";
        }

        // 3. Validar contraseña
        if (user.getContraseña().equals(password)) {
            // Éxito, Reseteamos intentos
            user.setIntentosFallidos(0);
            usuarioDao.actualizarIntentosYEstado(user);
            return "LOGIN_OK";
        } else {
            // Fallo: Aumentar contador
            int intentos = user.getIntentosFallidos() + 1;
            user.setIntentosFallidos(intentos);
            
            if (intentos >= maxIntentos) {
                user.setEstadoCuenta("BLOQUEADO");
                usuarioDao.actualizarIntentosYEstado(user); // Actualiza intentos y estado
                return "Cuenta bloqueada: Superaste los 3 intentos.";
            }
            
            usuarioDao.actualizarIntentosYEstado(user);
            return "Contraseña incorrecta. Intentos: " + intentos + "/3";
        }
    }
	
	public void cerrarSesion(int idUsuario) {}

	
	public void bloquearUsuario(int idUsuario) {}

	
}