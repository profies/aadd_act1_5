package es.palomafp.aadd.inm.dao.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import es.palomafp.aadd.inm.dao.IFamiliaProfesionalDAO;
import es.palomafp.aadd.inm.vo.FamiliaProfesional;

/**
 *
 * FamiliaProfesionalDao: Clase que implementa las operaciones del interfaz
 * IFamiliaProfesionalDAO.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 3 oct 2025
 * 
 * 
 */

public class FamiliaProfesionalDaoCSV implements IFamiliaProfesionalDAO {
	private final static String RUTA_FICHERO_FAMILIAS_PROFESIONALES = "C:\\Users\\ineva\\aadd\\inm\\act15\\familia_profesional.csv";
	private final static String RUTA_FICHERO_TMP_FAMILIAS_PROFESIONALES = "C:\\Users\\ineva\\aadd\\inm\\act15\\familia_profesional_tmp.csv";
	private static final String DELIMITADOR = "\\|";

	private File fichero = new File(RUTA_FICHERO_FAMILIAS_PROFESIONALES);

	@Override
	public FamiliaProfesional obtenerFamiliaProfesional(String codigoFamilia) {
		FamiliaProfesional familiaProfesional = null;

		try (BufferedReader bf = new BufferedReader(new FileReader(fichero))) {
			String linea;

			bf.readLine(); // Salta la línea de cabecera.
			while ((linea = bf.readLine()) != null) {

				// Procesar información de la Familia Profesional
				String[] camposFamilia = linea.split(DELIMITADOR);
				String codFamilia = camposFamilia[0].trim();
				String nombreFamilia = camposFamilia[1].trim();

				if (codigoFamilia != null && codigoFamilia.equals(codFamilia)) {
					familiaProfesional = new FamiliaProfesional();

					familiaProfesional.setCodigo(codFamilia);
					familiaProfesional.setNombre(nombreFamilia);

					break;
				}
			}
		} catch (

		FileNotFoundException e) {
			System.err.println("Fichero no encontrado: " + RUTA_FICHERO_FAMILIAS_PROFESIONALES);
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Error al leer el fichero: " + RUTA_FICHERO_FAMILIAS_PROFESIONALES);
			e.printStackTrace();
		}
		return familiaProfesional;
	}

	@Override
	public List<FamiliaProfesional> obtenerListaFamiliasProfesionales() {
		List<FamiliaProfesional> listaFamilias = null;

		try (BufferedReader bf = new BufferedReader(new FileReader(fichero))) {
			String linea;
			listaFamilias = new ArrayList<FamiliaProfesional>();

			bf.readLine(); // Salta la línea de cabecera.
			while ((linea = bf.readLine()) != null) {

				// Procesar información de la Familia Profesional
				String[] camposFamilia = linea.split("\\|");
				String codFamilia = camposFamilia[0].trim();
				String nombreFamilia = camposFamilia[1].trim();

				FamiliaProfesional familiaProfesional = new FamiliaProfesional();

				familiaProfesional.setCodigo(codFamilia);
				familiaProfesional.setNombre(nombreFamilia);
				listaFamilias.add(familiaProfesional);
			}
		} catch (

		FileNotFoundException e) {
			System.err.println("Fichero no encontrado: " + RUTA_FICHERO_FAMILIAS_PROFESIONALES);
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Error al leer el fichero: " + RUTA_FICHERO_FAMILIAS_PROFESIONALES);
			e.printStackTrace();
		}

		return listaFamilias;
	}

	@Override
	public void insertarFamiliaProfesional(FamiliaProfesional familiaProfesional) {
		String nuevaFamilia = String.format("%s|%s", familiaProfesional.getCodigo(), familiaProfesional.getNombre());

		try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_FICHERO_FAMILIAS_PROFESIONALES, true))) {
			writer.newLine(); // Añadir salto de línea antes
			writer.write(nuevaFamilia); // Escribir la nueva fila
		} catch (IOException e) {
			System.err.println("Error al escribir en el archivo: " + e.getMessage());
		}
	}

	@Override
	public void eliminarFamiliaProfesional(String codigoFamilia) {
		List<FamiliaProfesional> listaFamilias = obtenerListaFamiliasProfesionales();

		listaFamilias.removeIf(familiaProfesional -> familiaProfesional.getCodigo().equals(codigoFamilia));

		insertarFamiliasProfesionalesFichero(listaFamilias);

	}

	@Override
	public void actualizarFamiliaProfesional(FamiliaProfesional familiaProfesional) {
		List<FamiliaProfesional> listaFamilias = obtenerListaFamiliasProfesionales();

		// Se cambia el valor del nombre de la familia.
		for (FamiliaProfesional familiaProf : listaFamilias) {
			if (familiaProf.getCodigo().equals(familiaProfesional.getCodigo())){
				familiaProf.setNombre(familiaProfesional.getNombre());
			}
		}

		insertarFamiliasProfesionalesFichero(listaFamilias);
	}

	private void insertarFamiliasProfesionalesFichero(List<FamiliaProfesional> listaFamilias) {
		File ficheroTMP= new File(RUTA_FICHERO_TMP_FAMILIAS_PROFESIONALES); 
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(ficheroTMP))) {
			writer.write("codigo_familia|nombre_familia"); // Escribir la nueva fil
			for (FamiliaProfesional familiaProfesional : listaFamilias) {
				String nuevaFamilia = String.format("%s|%s", familiaProfesional.getCodigo(),
						familiaProfesional.getNombre());

				writer.newLine(); // Añadir salto de línea antes
				writer.write(nuevaFamilia); // Escribir la nueva fila

			}
			// Se elimina el fichero original y se renombra el temporal
		} catch (IOException e) {
			System.err.println("Error al escribir en el archivo: " + e.getMessage());
		}

		fichero.delete();
		boolean renombrado = ficheroTMP.renameTo(fichero);
		if (!renombrado) {
		    System.err.println("No se pudo renombrar el fichero temporal: " + ficheroTMP.getAbsolutePath());
		}

	}

}
