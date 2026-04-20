package modelo;

public class BackupRegistro {
    private int idBackup;
    private String fecha;
    private String tipo;
    private String ruta;
    private boolean exitoso;

    public void generarBackup() {}
    
    
    public void restaurar() {}
    
    
    
	public int getIdBackup() {
		return idBackup;
	}
	public void setIdBackup(int idBackup) {
		this.idBackup = idBackup;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getRuta() {
		return ruta;
	}
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	public boolean isExitoso() {
		return exitoso;
	}
	public void setExitoso(boolean exitoso) {
		this.exitoso = exitoso;
	}
    
    

}
