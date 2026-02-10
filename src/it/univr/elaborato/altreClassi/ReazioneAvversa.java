package it.univr.elaborato.altreClassi;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Classe della reazione avversa 
 * @category Classe di base
 * @version 1.0
 */
public class ReazioneAvversa {
	private String nome;			//Nome della reazione avversa
	private int livGravita = 0;		//Livello di gravita
	private String descrizione;		//Descrizione
	
	/**
	 * Costruttore della classe
	 * @param nome
	 */
	public ReazioneAvversa(String nome) {
		try (Scanner reader = new Scanner(new File("Database/ReazioniAvverse/" + nome + ".txt"))) {
			this.nome = reader.nextLine();
			livGravita = Integer.parseInt(reader.nextLine());
			descrizione = reader.nextLine();
		} catch (FileNotFoundException e) {
			System.out.println("Reazione non trovata");
		}
	}
	
	/**
	 * Ritorna il nome della reazione
	 * @return nome
	 */
	public String getNome() {
		return nome;
	}
	
	/**
	 * Ritorna il livello di gravita
	 * @return livello di gravita
	 */
	public int getLivGravita() {
		return livGravita;
	}
	
	/**
	 * Ritorna la descrizione
	 * @return descrizione
	 */
	public String getDescrizione() {
		return descrizione;
	}
	
}
