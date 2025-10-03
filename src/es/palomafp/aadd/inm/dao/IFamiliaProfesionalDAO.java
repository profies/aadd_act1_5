package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.vo.FamiliaProfesional;

/**
 *
 * IFamiliaProfesionalDAO: Interfaz que contiene las operaciones a realizar
 * sobre una Familia Profesional.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public interface IFamiliaProfesionalDAO {
	FamiliaProfesional obtenerFamiliaProfesional(String codigoFamilia);
	List<FamiliaProfesional> obtenerListaFamiliasProfesionales();
	void insertarFamiliaProfesional(FamiliaProfesional familiaProfesional);
	void eliminarFamiliaProfesional(String codigoFamiliia);
	void actualizarFamiliaProfesional(FamiliaProfesional familiaProfesional);
}
