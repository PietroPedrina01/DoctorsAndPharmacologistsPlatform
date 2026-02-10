package it.univr.elaborato.altreClassi;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Classe del Vaccino
 * @category Classe di base
 * @version 1.0
 */
public class Vaccino {
	private final String nome;			//Nome del vaccino
	private int numTotDosi = 0;			//Numero totale di dosi
	
	/**
	 * Costruttore della classe
	 * @param nome
	 */
	public Vaccino(String nome) {
		this.nome = nome;
		try(Scanner reader = new Scanner(new FileReader("Database/Vaccini/" + nome + "/dosi.txt"))) {
			numTotDosi = Integer.parseInt(reader.nextLine());
		} catch (IOException e1) {
			System.out.println("IO Error");
		}
	}

	/**
	 * Ritorna il nome del vaccino
	 * @return nome
	 */
	public String getNome() {
		return nome;
	}
	
	/**
	 * Ritorna il numero di dosi totali
	 * @return numero dosi
	 */
	public int getNumTotDosi() {
		return numTotDosi;
	}
	
	
}
