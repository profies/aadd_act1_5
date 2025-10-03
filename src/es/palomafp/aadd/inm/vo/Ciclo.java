package es.palomafp.aadd.inm.vo;

/**
 *
 * Ciclo: Clase que representa el contenido de un Ciclo Formativo
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public class Ciclo {
	private String codigo;
	private String descripcion;
	private int numeroHoras;
	private FamiliaProfesional familia;
	private Grado grado;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getNumeroHoras() {
		return numeroHoras;
	}

	public void setNumeroHoras(int numeroHoras) {
		this.numeroHoras = numeroHoras;
	}

	public FamiliaProfesional getFamilia() {
		return familia;
	}

	public void setFamilia(FamiliaProfesional familia) {
		this.familia = familia;
	}

	public Grado getGrado() {
		return grado;
	}

	public void setGrado(Grado grado) {
		this.grado = grado;
	}

	@Override
	public String toString() {
		return "Ciclo [codigo=" + codigo + ", descripcion=" + descripcion + ", numeroHoras=" + numeroHoras
				+ ", familia=" + familia + ", grado=" + grado + "]";
	}

}
