package modelo;

import java.time.LocalDate;

public class Cuenta {

    private int idCuenta;
    private double saldo;
    private LocalDate fechaCreacion;
    private String estado;
	private int idUsuario;
    
    
	public Cuenta() {
		
	}
    public Cuenta(int idCuenta, double saldo, LocalDate fechaCreacion, String estado, int idUsuario) {
    	
    	this.idCuenta = idCuenta;
    	this.saldo = saldo;
    	this.fechaCreacion = fechaCreacion;
    	this.estado = estado;
    	this.idUsuario = idUsuario;
    	
    	
    	
    }
    
    
    public int getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(int idCuenta) {
		this.idCuenta = idCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDate fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getEstado() {
		return estado;
	}
 
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	
	public int getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}


	
	

	

    
   
}
