package es.palomafp.aadd.inm.dao;

import es.palomafp.aadd.inm.vo.Grado;

/**
 *
 * IGradoDAO: Interfaz que contiene las operaciones a realizar sobre un Grado.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public interface IGradoDAO {
	Grado obtenerGrado(String codigoGrado);
}
