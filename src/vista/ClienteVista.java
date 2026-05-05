package vista;
import util.InputReader;

public class ClienteVista {
	
	

	public static double PedirDouble (String mensaje) {
		
		double cantidad = InputReader.readDouble(mensaje);
		
		
		return cantidad;
	
	}
	
	public static int PedirInt (String mensaje) {
		
		int cantidad = InputReader.readInt(mensaje);
		
		
		return cantidad;
	
	}
	
	
	
	
	public static void mostrarOpcionesCliente() {
		System.out.println("\n╔════════════════════════════════╗");
		System.out.println("║      MENÚ BANCO DIGITAL        ║");
		System.out.println("╠════════════════════════════════╣");
		System.out.println("║ 1. Consultar saldo             ║");
		System.out.println("║ 2. Ingresar Dinero             ║");
		System.out.println("║ 3. Retirar Dinero              ║");
		System.out.println("║ 3. Realizar Transferencia      ║");
		System.out.println("║ 0. Salir                       ║");
		System.out.println("╚════════════════════════════════╝");
	}
	
	
}
