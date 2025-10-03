package es.palomafp.aadd.inm.vo;

/**
 *
 * Grado: Clase que representa el contenido de un Grado
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class Grado {
	private String codigo;
	private String nombre;
	private String categoria;
	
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
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	@Override
	public String toString() {
		return "Grado [codigo=" + codigo + ", nombre=" + nombre + ", categoria=" + categoria + "]";
	}
	
}
