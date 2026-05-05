package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;



import modelo.Cuenta;

	public class CuentaDao {
	
		public CuentaDao() {
			// TODO Auto-generated constructor stub
			
		}
		
		
	/**
	 * Obtiene todas las cuentas de la base de datos.
	 *
	 * @return Lista de cuentas
	 */
	public List<Cuenta> listarTodos() {

	    List<Cuenta> lista = new ArrayList<>();

	    String sql = "SELECT idCuenta, saldo, fechaCreacion, estado, idUsuario FROM cuenta";

	    try (Connection con = ConexionDB.getConnection();
	         Statement stmt = con.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {

	        while (rs.next()) {

	            int idCuenta = rs.getInt("idCuenta");
	            double saldo = rs.getDouble("saldo");
	            LocalDate fechaCreacion = rs.getDate("fechaCreacion").toLocalDate();
	            String estado = rs.getString("estado");
	            int idUsuario = rs.getInt("idUsuario");

	            lista.add(new Cuenta(idCuenta, saldo, fechaCreacion, estado, idUsuario));
	            
	          
	        }

	    } catch (Exception e) {
	        System.err.println("Error en listarTodos(): " + e.getMessage());
	    }

	    return lista;
	}

	/**
	 * Clase encargada de acceder a la base de datos para operaciones de Cuenta.
	 */

	    /**
	     * Busca una cuenta por su id.
	     * 
	     * @param id Identificador de la cuenta
	     * @return Cuenta encontrada o null si no existe
	     */
	    public Cuenta buscarPorId(int idCuenta) {

	        Cuenta cuenta = null;
	        String sql = "SELECT * FROM cuenta WHERE id = ?";

	        try (Connection con = ConexionDB.getConnection();
	                PreparedStatement ps = con.prepareStatement(sql)) {

	               ps.setInt(1, idCuenta);

	               try (ResultSet rs = ps.executeQuery()) {
	                   if (rs.next()) {
	                       cuenta = new Cuenta(
	                           rs.getInt("idCuenta"),
	                           rs.getDouble("saldo"),
	                           rs.getDate("fechaCreacion").toLocalDate(),
	                           rs.getString("estado"),
	                           rs.getInt("idUsuario")
	                       );
	                   }
	               }
	           } catch (SQLException e) {
	               e.printStackTrace();
	           }
	           return cuenta;
	       }

	    /**
	     * Actualiza los datos de una cuenta en la base de datos.
	     * 
	     * @param cuenta Cuenta con los datos actualizados
	     */
	    public void actualizarSaldo(int idCuenta, double nuevoSaldo) {
	        String sql = "UPDATE cuenta SET saldo = ? WHERE idCuenta = ?";

	        try (Connection con = ConexionDB.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setDouble(1, nuevoSaldo);
	            ps.setInt(2, idCuenta);
	            ps.executeUpdate();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
