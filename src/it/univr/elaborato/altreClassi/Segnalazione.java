package it.univr.elaborato.altreClassi;

import java.time.LocalDate;

public class Segnalazione { 
	private int codiceSegnalazione;			//Codice della segnalazione
	private int codicePaziente;				//Codice del paziente
	private String reazAvversa;				//Nome della reazione avversa
	private LocalDate dataSegnalazione;		//Data della reazione avversa
	private LocalDate dataReazione;			//Data della segnalazione
	private String medico;					//Nome del medico che effetttua la segnalzione
	
	/**
	 * Costruttore della classe che crea una segnlazione con una specifica data
	 * @param codicePaziente
	 * @param codiceSegnalazione
	 * @param reazAvversa
	 * @param dataReazione
	 * @param dataSegnalazione
	 * @param medico
	 */
	public Segnalazione(int codicePaziente, int codiceSegnalazione, String reazAvversa, LocalDate dataReazione, 
						LocalDate dataSegnalazione, String medico) { 
		this.codicePaziente = codicePaziente;
		this.codiceSegnalazione = codiceSegnalazione;
		this.reazAvversa = reazAvversa;
		this.dataReazione = dataReazione;
		this.dataSegnalazione = dataSegnalazione;
		this.medico = medico;
	}
	
	/**
	 * Costruttore della classe che crea una segnlazione con la data odierna
	 * @param codicePaziente
	 * @param codiceSegnalazione
	 * @param reazAvversa
	 * @param dataReazione
	 * @param medico
	 */
	public Segnalazione(int codicePaziente, int codiceSegnalazione, String reazAvversa, LocalDate dataReazione, String medico) { 
		this.codicePaziente = codicePaziente;
		this.codiceSegnalazione = codiceSegnalazione;
		this.reazAvversa = reazAvversa;
		this.dataReazione = dataReazione;
		this.dataSegnalazione = LocalDate.now();
		this.medico = medico;
	}
	
	/**
	 * Metodo toString
	 */
	public String toString() {
		String res="";
		res+= "Data segnalazione: " + dataSegnalazione.getDayOfMonth()+"/"+dataSegnalazione.getMonthValue()+"/"+dataSegnalazione.getYear() +"\n";
		res+= "Data reazione: " + dataReazione.getDayOfMonth()+"/"+dataReazione.getMonthValue()+"/"+dataReazione.getYear() +"\n";
		res+= "Reazione avversa: " + reazAvversa + "\n";
		res+= "Codice Paziente: " + codicePaziente+"\n";
		res+= "Nome medico: " + medico +"\n\n";
		return res;
	}
	
	/**
	 * Ritorna il codice univoco del paziente
	 * @return codice del paziente
	 */
	public int getPaziente() {
		return codicePaziente;
	}
	
	/**
	 * Ritorna il codice della reazione
	 * @return codice della segnalaione
	 */
	public int getSegnalazione() {
		return codiceSegnalazione;
	}
	
	/**
	 * Ritorna il nome della reazione avversa
	 * @return nome della rezione avversa
	 */
	public String getReazAvversa() {
		return reazAvversa;
	}
	
	/**
	 * Ritorna la data della segnalazione
	 * @return data segnalazione
	 */
	public LocalDate getDataSegnalazione() {
		return dataSegnalazione;
	}
	
	/**
	 * Ritorna la data della reazione avversa
	 * @return data reazione avversa
	 */
	public LocalDate getDataReazione() {
		return dataReazione;
	}
	
	/**
	 * Ritorna il nome del medico
	 * @return nome medico
	 */
	public String getMedico() {
		return medico;
	}
	
}
