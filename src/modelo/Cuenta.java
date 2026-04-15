package modelo;

public class Cuenta {

    private int idCuenta;
    private double saldo;
    private String fechaCreacion;
    private String estado;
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

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	private Usuario usuario;

    public void ingresarDinero(double cantidad) { }

    public void retirarDinero(double cantidad) { }

    public double consultarSaldo() { }

    public java.util.List<Transaccion> obtenerHistorial() { }
}
