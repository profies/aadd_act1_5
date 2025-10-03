package es.palomafp.aadd.inm.vo;

/**
 *
 * FamiliaProfesional: Clase que representa el contenido de una Familia Profesional
 *
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public class FamiliaProfesional {
	private String codigo;
	private String nombre;
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@Override
	public String toString() {
		return "FamiliaProfesional [codigo=" + codigo + ", nombre=" + nombre + "]\n";
	}
	
}

