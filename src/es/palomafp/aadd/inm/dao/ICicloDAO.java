package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.vo.Ciclo;

/**
 *
 * ICicloDAO: Interfaz que contiene las operaciones a realizar sobre un Ciclo
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public interface ICicloDAO {
	Ciclo obtenerCiclo(String codigoCiclo);
	List<Ciclo> obtenerListaCiclosPorFamiliaGrado(String codigoFamilia, String codigoGrado);

}

