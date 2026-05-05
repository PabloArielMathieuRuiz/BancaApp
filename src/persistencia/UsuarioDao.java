package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modelo.Cliente;
import modelo.Cuenta;
import modelo.Empleado;
import modelo.Usuario;

/**
 * Clase de acceso a datos (DAO) para la gestión de usuarios en la base de datos.
 * Proporciona métodos para la búsqueda, registro y actualización de seguridad de los usuarios.
 * 
 * @author Pablo
 * @version 1.1
 */

public class UsuarioDao {

	Cuenta cuenta;

	public UsuarioDao() {

		cuenta = new Cuenta();
	}

	/**
	 * Recupera un usuario de la base de datos utilizando su correo electrónico.
	 * 
	 * Este método identifica el rol del usuario (Admin/Empleado o Cliente) e instancia 
	 * la subclase correspondiente de {@link Usuario}.
	 * 
	 *
	 * @param email Correo electrónico único del usuario.
	 * @return Una instancia de Empleado o Cliente según el rol; 
	 *         null si no se encuentra el usuario.
	 */
	public Usuario buscarPorEmail(String email) {
		Usuario usuario = null;
		String sql = "SELECT * FROM usuario WHERE email = ?";

		try (Connection con = ConexionDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, email);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {


					int idRol = rs.getInt("idRol");
					// Decidimos qué hijo de Usuario crear
					if (idRol == 1 || idRol == 3) {
						usuario = new Empleado(); // Admin o Empleado
					} else {
						usuario = new Cliente();
					}



					// Como Usuario es abstract, instanciamos un Cliente (o Empleado según el rol)
					 
					usuario.setIdUsuario(rs.getInt("idUsuario"));
					usuario.setNombre(rs.getString("nombre"));
					usuario.setDni(rs.getString("dni"));
					usuario.setEmail(rs.getString("email"));
					usuario.setContraseña(rs.getString("contraseña"));
					usuario.setEstadoCuenta(rs.getString("estadoCuenta"));
					usuario.setIntentosFallidos(rs.getInt("intentosFallidos"));
					
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al buscar usuario por email: " + e.getMessage());
		}
		return usuario;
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
	public void actualizarIntentosYEstado(Usuario usuario) {
		String sql = "UPDATE usuario SET intentosFallidos = ?, estadoCuenta = ? WHERE idUsuario = ?";

		try (Connection con = ConexionDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, usuario.getIntentosFallidos());
			ps.setString(2, usuario.getEstadoCuenta());
			ps.setInt(3, usuario.getIdUsuario());

			ps.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Error al actualizar seguridad del usuario: " + e.getMessage());
		}
	}
	
	/**
	 * Inserta un nuevo registro de usuario en la base de datos.
	 * 
	 * Por defecto, los usuarios se registran con el estado "activo" y con 
	 * cero intentos fallidos de inicio de sesión.
	 * 
	 *
	 * @param user El objeto {@link Usuario} (Cliente o Empleado) que se desea persistir.
	 */
	//esto es lo que creo que dices con lo de "save" si le tengo que cambiar el nombre de algo no dude en decirmelo	
	public void registrarUsuario (Usuario user) {
		
		String sql = "INSERT INTO Usuario (nombre, dni, email, contrasena, estadoCuenta, intentosFallidos) VALUES (?, ?, ?, ?, ?, ?)";
		
		try (Connection con = ConexionDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getNombre());
            ps.setString(2, user.getDni());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getContraseña());
            ps.setString(5, "activo");
            ps.setInt(6, 0);
            
           

			ps.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Error al registrar el usuario: " + e.getMessage());
		}
		
	}


}
