package it.univr.elaborato.altreClassi;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Classe fattori di rischio
 * @category Classe di base
 * @version 1.0
 */
public class FattoreRischio {
	private String nome;			//Nome del fattore di rischio
	private String descrizione;		//Descrizione in linguaggio naturale
	private int livRischio;			//Livello di rischio
	
	/**
	 * Costruttrure della classe
	 * @param nome del vaccino
	 */
	protected FattoreRischio(String nome) {			
		try (Scanner reader = new Scanner(new File("Database/FattoriRischio/" + nome + ".txt"))){
			this.nome = reader.nextLine();
			this.descrizione = reader.nextLine();
			this.livRischio = reader.nextInt();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Ritorna il nome del fattore di rischio
	 * @return nome
	 */
	public String getNome() {
		return nome;
	}
	
	/**
	 * Ritorna la descrizione del fattore di rischio
	 * @return descrizione
	 */
	public String getDescrizione() {
		return descrizione;
	}
	
	/**
	 * Ritorna il livello di rischio del fattore di rischio
	 * @return livello
	 */
	public int getLivRischio() {
		return livRischio;
	}
	
}
