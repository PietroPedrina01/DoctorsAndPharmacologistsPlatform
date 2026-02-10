package it.univr.elaborato.altreClassi;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Classe di Paziente
 * @category Classe di base
 * @version 2.0
 */
public class Paziente {
	private int codice;				//Codice univoco
	private LocalDate annoNascita;	//Anno di nascita
	private String provincia;			//Provinvia di nascita
	private String professione;		//Professione
	
	/**
	 * Costruttrure della classe
	 * @param codice
	 * @param annoNascita
	 * @param provincia
	 * @param professione
	 */
	public Paziente(int codice) {
		try (Scanner reader = new Scanner(new File("Database/Pazienti/"+codice+"/dettagli.txt"))){
			this.codice = codice;
			int d=reader.nextInt();
			int m=reader.nextInt();
			int y=reader.nextInt();
			reader.nextLine();
			this.annoNascita = LocalDate.of(y, m, d);
			this.provincia = reader.nextLine();
			this.professione = reader.nextLine();
		}catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	
	/**
	 * Ritorna il codice del paziente
	 * @return codice
	 */
	public int getCodice() {
		return codice;
	}
	
	/**
	 * Ritorna la data di nascita del paziente
	 * @return data di nascita
	 */
	public LocalDate getNascita() {
		return annoNascita;
	}
	
	/**
	 * Ritorna la provincia di nascita del paziente
	 * @return provincia
	 */
	public String getProvincia() {
		return provincia;
	}
	
	/**
	 * Ritorna la professione del paziente
	 * @return professione
	 */
	public String getProfessione() {
		return professione;
	}
	
}
