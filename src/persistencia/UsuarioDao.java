package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modelo.Cliente;
import modelo.Cuenta;
import modelo.Empleado;
import modelo.Usuario;

public class UsuarioDao {

	Cuenta cuenta;

	public UsuarioDao() {

		cuenta = new Cuenta();
	}

	/**
	 * Busca una cuenta en la base de datos a partir de su identificador.
	 *
	 * @param id Identificador único de la cuenta a buscar.
	 * @return Objeto Cuenta si se encuentra en la base de datos, null en caso contrario.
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

	//esto es lo que creo que dices con lo de "save" si le tengo que cambiar el nombre de algo no dude en decirmelo	
	public void registrarUsuario () {
		
		String sql = "UPDATE usuario SET intentosFallidos = ?, estadoCuenta = ? WHERE idUsuario = ?";

		try (Connection con = ConexionDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, usuario.getIntentosFallidos());
			ps.setString(2, usuario.getEstadoCuenta());
			ps.setInt(3, usuario.getIdUsuario());

			ps.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Error al registrar el usuario: " + e.getMessage());
		}
		
	}


}
