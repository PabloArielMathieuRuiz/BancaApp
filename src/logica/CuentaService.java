package logica;

import modelo.Cuenta;
import persistencia.CuentaDao;


/**
 * Clase de servicio que gestiona las operaciones financieras de las cuentas bancarias.
 * 
 * Proporciona la lógica de negocio para ingresos, retiros y transferencias entre cuentas,
 * incluyendo validaciones de saldo y existencia de datos.
 * 
 * 
 * @author Pablo
 * @version 1.1
 */
public class CuentaService {
	
	private CuentaDao cuentaDao;
	
	public CuentaService() {
		
		cuentaDao = new CuentaDao();

	}
	
	    
	    
	    /**
		 * Realiza el ingreso de una cantidad de dinero en una cuenta específica.
		 * 
		 * @param idCuenta Identificador único de la cuenta destino.
		 * @param cantidad Monto a ingresar (debe ser estrictamente positivo).
		 * @return Un String con el mensaje de éxito "Ingreso exitoso")
		 *         o el detalle del error encontrado.
		 */

	    public String ingresar(int idCuenta, double cantidad) {
	        Cuenta cuenta = cuentaDao.buscarPorId(idCuenta);
	        
	        if (cuenta == null) {
	            return "Error: La cuenta no existe.";
	        }
	        
	        if (cantidad <= 0) {
	            return "Error: La cantidad a ingresar debe ser mayor que 0.";
	        }

	        double nuevoSaldo = cuenta.getSaldo() + cantidad;
	        cuentaDao.actualizarSaldo(idCuenta, nuevoSaldo);
	        return "Ingreso exitoso";
	    }

	    
	    /**
		 * Gestiona la retirada de fondos de una cuenta bancaria.
		 * 
		 * El método valida que la cuenta exista y que disponga de saldo suficiente
		 * antes de proceder con la actualización en la base de datos.
		 * <
		 * 
		 * @param idCuenta Identificador de la cuenta de origen.
		 * @param cantidad Monto a retirar.
		 * @return code String con el resultado de la operación: 
		 *         "Retiro exitoso", "Cuenta no encontrada" o "Saldo insuficiente".
		 */
	    
	    public String retirar(int idCuenta, double cantidad) {
	        Cuenta cuenta = cuentaDao.buscarPorId(idCuenta);
	        if (cuenta == null) return "Cuenta no encontrada";
	        
	        // Validación de saldo suficiente
	        if (cuenta.getSaldo() < cantidad) {
	            return "Saldo insuficiente. Tienes: " + cuenta.getSaldo();
	        }

	        double nuevoSaldo = cuenta.getSaldo() - cantidad;
	        cuentaDao.actualizarSaldo(idCuenta, nuevoSaldo);
	        return "Retiro exitoso";
	    }

	    
	    /**
		 * Ejecuta una transferencia de fondos entre dos cuentas.
		 * 
		 * El proceso es atómico a nivel lógico: intenta retirar de la cuenta de origen y,
		 * si tiene éxito, ingresa en la de destino. En caso de que el ingreso falle,
		 * se realiza una devolución manual a la cuenta de origen para mantener la integridad.
		 * 
		 * 
		 * @param idOrigen  ID de la cuenta que envía el dinero.
		 * @param idDestino ID de la cuenta que recibe el dinero.
		 * @param cantidad  Monto de la transferencia.
		 * @return Un String indicando si la transferencia fue exitosa o el motivo del fallo.
		 */
	    
	    public String transferencia(int idOrigen, int idDestino, double cantidad) {
	        // 1. Intentamos retirar de la cuenta de origen
	        String resultadoRetiro = retirar(idOrigen, cantidad);
	        // 2. Si el retiro funcionó, intentamos ingresar en la cuenta de destino
	        String resultadoIngreso = ingresar(idDestino, cantidad);
	        
	        
	        
	        // Si el retiro no fue exitoso, devolvemos el error que dio (ej: saldo insuficiente)
	        if (!resultadoRetiro.equals("Retiro exitoso")) {
	            return resultadoRetiro;
	        }

	        
	        if (resultadoIngreso.equals("Ingreso exitoso")) {
	            return "Transferencia realizada con éxito.";
	        } else {
	            // Caso de seguridad: Si el ingreso falla, ej: cuenta destino no existe 
	            // devolvemos el dinero a la cuenta de origen.
	            ingresar(idOrigen, cantidad);
	            return "Error en la cuenta destino: " + resultadoIngreso;
	        }
	    }
	
	
}
