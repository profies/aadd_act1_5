package es.palomafp.aadd.inm;

import java.util.List;

import es.palomafp.aadd.inm.dao.IFamiliaProfesionalDAO;
import es.palomafp.aadd.inm.dao.impl.FamiliaProfesionalDaoCSV;
import es.palomafp.aadd.inm.vo.FamiliaProfesional;

/**
 *
 * GestorFormacion: Clase que se encarga de gestionar Formación (Familias,
 * Grados y Ciclos)
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class GestorFormacion {
	public static void main(String[] args) {
//		String operacion= args[0];
		String operacion = "B";
		String codigoFamilia = args[1];
		String nombreFamilia = args[2];

		// Se declaran las variables como Interfaces y se construyen como
		// implementaciones.
		IFamiliaProfesionalDAO iFamiliaProfesionalDAO = new FamiliaProfesionalDaoCSV();
		
//		IGradoDAO iGradoDAO = new GradoDao();
//		ICicloDAO iCicloDAO = new CicloDao();

		switch (operacion) {
		case "L":
			List<FamiliaProfesional> listaFamilias = iFamiliaProfesionalDAO.obtenerListaFamiliasProfesionales();
			System.out.println(listaFamilias);

			break;
		case "C": {
			FamiliaProfesional familiaProfesional = iFamiliaProfesionalDAO.obtenerFamiliaProfesional(codigoFamilia);
			System.out.println(familiaProfesional);

			break;
		}
		case "I": {
			FamiliaProfesional familiaProfesional = iFamiliaProfesionalDAO.obtenerFamiliaProfesional(codigoFamilia);
			// Si el código existe en el fichero se lanza mensaje
			if (familiaProfesional != null) {
				System.out.println("El código de familia profesional ya existe.");
			} else { // Inserción
				familiaProfesional = new FamiliaProfesional();
				familiaProfesional.setCodigo(codigoFamilia);
				familiaProfesional.setNombre(nombreFamilia);
				iFamiliaProfesionalDAO.insertarFamiliaProfesional(familiaProfesional);
			}

			break;
		}
		case "B": {
			iFamiliaProfesionalDAO.eliminarFamiliaProfesional(codigoFamilia);
			break;
		}
		case "M": {
			FamiliaProfesional familiaProfesional =new FamiliaProfesional();
			familiaProfesional.setCodigo(codigoFamilia);
			familiaProfesional.setNombre(nombreFamilia);
			iFamiliaProfesionalDAO.actualizarFamiliaProfesional(familiaProfesional);
			break;			
		}
		}

	}
}
