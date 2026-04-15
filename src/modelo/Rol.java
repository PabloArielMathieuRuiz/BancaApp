package modelo;

public class Rol {

    private int idRol;
    private String nombreRol;
    private java.util.List<Permiso> permisos;

    public int getIdRol() {
		return idRol;
	}

	public void setIdRol(int idRol) {
		this.idRol = idRol;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	public java.util.List<Permiso> getPermisos() {
		return permisos;
	}

	public void setPermisos(java.util.List<Permiso> permisos) {
		this.permisos = permisos;
	}

	public void añadirPermiso(Permiso p) { }

    public void eliminarPermiso(Permiso p) { }
}
