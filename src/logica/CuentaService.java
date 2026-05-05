package logica;

import modelo.Cuenta;
import persistencia.CuentaDao;

public class CuentaService {
	
	    private CuentaDao cuentaDao = new CuentaDao();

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
