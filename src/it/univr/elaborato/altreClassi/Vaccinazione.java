package it.univr.elaborato.altreClassi;

import java.time.LocalDate;

/**
 * Classe della Vaccinazione
 * @category Classe di base
 * @version 1.0
 */
public class Vaccinazione {
	private final String vaccino;		//Nome del vaccino
	private final int numDose;			//numero della dose
	private final String sede;			//Sede della vaccinazione
	private final LocalDate data;  		//Data di vaccinazione
	
	/**
	 * Costruttore della classe
	 * @param vaccino
	 * @param numDose
	 * @param sede
	 * @param data
	 */
	public Vaccinazione(String vaccino, int numDose, String sede, LocalDate data) {	
		this.vaccino = vaccino;
		this.numDose = numDose;
		this.sede = sede;
		this.data = data;
	}
	
	/**
	 * Ritorna il nome del vaccino
	 * @return nome del vaccino
	 */
	public String getVaccino() {
		return vaccino;
	}
	
	/**
	 * Ritorna il numero della dose
	 * @return numero di dose
	 */
	public int getNumDose() {
		return numDose;
	}
	
	/**
	 * Ritorna la sede della vacinazione
	 * @return sede di vaccinazione
	 */
	public String sede() {
		return sede;
	}
	
	/**
	 * Ritorna la data della vaccinazione
	 * @return data della vaccinazione
	 */
	public LocalDate getData() {
		return data;
	}
}
