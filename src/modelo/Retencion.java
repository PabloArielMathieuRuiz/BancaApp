package modelo;

public class Retencion {

    private int idRetencion;
    private double importe;
    private String fechaInicio;
    private String fechaFin;
    private String estado;
    private Cuenta cuenta;

    public int getIdRetencion() {
		return idRetencion;
	}

	public void setIdRetencion(int idRetencion) {
		this.idRetencion = idRetencion;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Cuenta getCuenta() {
		return cuenta;
	}

	public void setCuenta(Cuenta cuenta) {
		this.cuenta = cuenta;
	}

	public void aplicarRetencion() { }

    public void liberarRetencion() { }

    public String consultarEstado() { 
    	return "";
    }


}