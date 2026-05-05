package lanzador;

import persistencia.CuentaDao;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		CuentaDao cd = new CuentaDao();
		
		cd.listarTodos();
	}

}
