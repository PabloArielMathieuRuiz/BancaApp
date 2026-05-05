package controlador;

import vista.ClienteVista;


public class Controlador {
		
		public void mostrarMenu() {
			boolean salir = false;

			while (!salir) {
				ClienteVista.mostrarOpcionesCliente();

				int opcion = ClienteVista.PedirInt("Seleccione una opción: ");

				switch (opcion) {
				case 1:
					//consulta saldo
					break;
				case 2:
					//ingresar dinero
					break;
				case 3:
					//retirar dinero
					break;
				case 4:
					//transferencia
				case 0:
					salir = true;
					System.out.println("\n¡Gracias por usar nuestro sistema bancario!");
					break;
				default:
					System.out.println("\n✗ Opción no válida. Intente de nuevo.");
				}
			}
		}
		
		
		
		
		
		
	}
	

