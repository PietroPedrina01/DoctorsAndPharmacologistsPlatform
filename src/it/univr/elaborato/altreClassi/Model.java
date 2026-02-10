package it.univr.elaborato.altreClassi;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import it.univr.elaborato.soggetti.Farmacologo;
import it.univr.elaborato.soggetti.Medico;

/**
 * Classe model che si occupa di gestire tutti i dati
 * @category Model
 * @version 1.0
 */
public class Model {
	private static Model instance = null;		//Istanza di model
	
	/**
	 * Ritorna un'istanza univoca della classe model
	 * @return instance
	 */
	public static Model getInstance() {
		if (instance == null)
			instance = new Model();
		return instance;
	}
	
	/**Ritorna un lista con tutte le segnalazioni relative al farmacologo dopo una certa data
	 *@param la data da cui cercare
	 *@return Lista di segnalazioni
	 */
	public List<Segnalazione> allSegnalazioni(LocalDate base){		
		List<Segnalazione> list=new ArrayList<>();
		File path = new File("Database/Segnalazioni");
		//Per tutte le segnalazioni eseguite
		for (File segnalazione : path.listFiles()) {
			//Salto i due file 
			if (segnalazione.getName().equals("0esempio.txt") || segnalazione.getName().equals("codiciProgressivi.txt"))
					continue;
			//Creo la stringa della segnalazione
			int index = segnalazione.getName().indexOf(".");
			int codiceSegnalazione = Integer.parseInt(segnalazione.getName().substring(0, index));
			Segnalazione segnlazione = getSegnalazione(base, "Database/Segnalazioni/"+segnalazione.getName(), codiceSegnalazione);
			if (segnlazione != null) 
				list.add(segnlazione);
		}
		return list;
	}
	
	/**Ritorna la lista di segnalazioni per sede di vaccinazione
	 * @param sede di vaccinazione
	 * @return Lista di segnalazioni
	 */
	public List<Segnalazione> segnalazioniPerSede(String sede){		
		Scanner readerSede;
		List<Segnalazione> list = new ArrayList<>();
		
		try {
			//Leggiamo il file delle segnalazioni appartenente alla sede specificata
			readerSede = new Scanner (new File("Database/Sedi/"+sede+"/segnalazioni.txt"));
			
			while(readerSede.hasNextLine()) {
				//Apriamo la relativa segnalazione
				int codiceSegn = Integer.parseInt(readerSede.nextLine());
				Segnalazione segnalazione= getSegnalazione(null,"Database/Segnalazioni/"+codiceSegn+".txt", codiceSegn);				
				if (segnalazione != null) list.add(segnalazione);			
			}
			readerSede.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato della sede");
		}
		return list;
	}
	
	/**Ritorna la lista di segnalazioni per provincia di vaccinazione
	 * @param provincia di vaccinazione
	 * @return Lista di segnalazioni
	 */
	public List<Segnalazione> segnalazioniPerProvincia(String provincia){		
		Scanner readerProvincia;
		List<Segnalazione> list = new ArrayList<>();
		
		try {
			//Leggiamo il file delle segnalazioni appartenente alla provincia specificata
			readerProvincia = new Scanner (new File("Database/Province/"+ provincia +"/segnalazioni.txt"));
			
			while(readerProvincia.hasNextLine()) {
				//Apriamo la relativa segnalazione
				int codiceSegn = Integer.parseInt(readerProvincia.nextLine());
				Segnalazione segnalazione= getSegnalazione(null,"Database/Segnalazioni/"+codiceSegn+".txt", codiceSegn);				
				if (segnalazione != null ) list.add(segnalazione);			
			}
			readerProvincia.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato della provincia");
		}
		return list;
	}
	
	/**Ritorna la lista di segnalazioni per vaccino
	 * @param vaccino
	 * @return Lista di segnalazioni
	 */
	public List<Segnalazione> segnalazioniPerVaccino(String vaccino){		
		Scanner readerVaccino;
		List<Segnalazione> list = new ArrayList<>();
		
		try {
			//Leggiamo il file segnalazioni.txt relativo al vaccino passato a parametro
			readerVaccino = new Scanner (new File("Database/Vaccini/"+vaccino+"/segnalazioni.txt"));
			while(readerVaccino.hasNextLine()) {
				//Apriamo la relativa segnalazione
				int codiceSegn = Integer.parseInt(readerVaccino.nextLine());
				Segnalazione segnalazione= getSegnalazione(null,"Database/Segnalazioni/"+codiceSegn+".txt", codiceSegn);
				if (segnalazione!=null) list.add(segnalazione);
			}
			readerVaccino.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato del vaccino");
		}
		return list;
	}
	
	/**Ritorna la lista di segnalazioni gravi per vaccino dopo la data specificata
	 * @param vaccino, data dopo cui vedere le segnalazioni(massimo un mese prima)
	 * @return Lista di segnalazioni
	 */
	public List<Segnalazione> segnalazioniGraviPerVaccino(String vaccino, LocalDate base){		
		Scanner readerVaccino;
		List<Segnalazione> list = new ArrayList<>();
		try {
			//Cerchiamo tra le reazioni gravi di un mese quelle nel range di tempo specifiato
			readerVaccino = new Scanner (new File("Database/Vaccini/"+vaccino+"/segnalazioniGravi.txt"));
			while(readerVaccino.hasNextLine()) {
				//Andiamo ad aprire la relativa segnalazione
				int codiceSegn = Integer.parseInt(readerVaccino.nextLine());
				Segnalazione segnalazione= getSegnalazione(base,"Database/Segnalazioni/"+codiceSegn+".txt", codiceSegn);
				if (segnalazione!=null) list.add(segnalazione);
			}
			readerVaccino.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato delle reazioni gravi del vaccino");
		}
		return list;
	}
	
	public ArrayList<String> visualizzareTuttiControlli() {
		ArrayList<String> result = new ArrayList<>();
		try (Scanner reader = new Scanner(new File("Database/Controlli/ControlliProposti.txt"))) {
			reader.nextLine(); reader.nextLine();
			while (reader.hasNext()) {
				result.add(reader.nextLine());
			}
		} catch (FileNotFoundException e) {
			System.out.println("File Database/Controlli/ControlliProposti.txt non trovato");
		}
		
		return result;
	}
	
	/**Genera una segnalazione per il vaccino specificato dal farmacologo
	 * @param vaccino, descrizione della fase di controllo, farmacologo
	 */
	public void appendControllo(String vaccino, String descrizione, Farmacologo farmacologo){
		try(BufferedWriter writer=new BufferedWriter(new FileWriter("Database/Controlli/controlliProposti.txt",true))){
			writer.write(vaccino+" "+descrizione+" ");
			writer.write(LocalDate.now().getDayOfMonth()+" " + LocalDate.now().getMonthValue() + " "+LocalDate.now().getYear() +" ");
			writer.write(farmacologo.getName()+"\n");
		} catch (IOException e) {
			System.out.println("Errore di I/O nella funzione appendControllo");
		}
	}
	
	/**Controlla se la data passata a parametro viene successivamente a quella di nascita del paziente
	 * @param codice del paziente
	 * @param data da confrontare
	 */
	public boolean controlloData(int codice, LocalDate other) {
		try(Scanner reder = new Scanner(new File("Database/Pazienti/"+codice+"/dettagli.txt"))){
			int d =reder.nextInt(),m =reder.nextInt(),y =reder.nextInt();
			LocalDate dataNascita = LocalDate.of(y, m, d);
			if (dataNascita.compareTo(other)>=0)
				return true;
			else return false;
		} catch (FileNotFoundException e) {
			System.out.println("File del paziente non trovato");
		}
		return false;
	}
	
	/**
	 * Ritorna un fattore di rischio dato il nome
	 * @param nome
	 * @return fattore di Rischio
	 */
	public FattoreRischio getFattoreRischio(String nome) {
		return new FattoreRischio(nome);
	}
	
	/**
	 * Ritorna una lista di tutti i fattori di rischio
	 * @param codicePaziente
	 * @return ArrayList di fattori di rischio
	 */
	public ArrayList<FattoreRischio> getAllFattoriRischio(int codicePaziente) {
		ArrayList<FattoreRischio> fattoriRischio = new ArrayList<>();
		//Andiamo ad acquisire tutti i fattori di rischio
		try (Scanner reader 
				= new Scanner(new File("Database/Pazienti/" + codicePaziente + "/fattoriRischio.txt"))) { 
			while(reader.hasNextLine()) {
				FattoreRischio fR = new FattoreRischio(reader.nextLine());
				fattoriRischio.add(fR);
			}
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato delle reazioni Avverse del paziente");
		}		
		return fattoriRischio;
	}
	
	/**
	 * Esegue l'attach di un fattore di rischio ad un paziente
	 * @param codicePaziente
	 * @param nomeReazione
	 */
	public void attachFattoreRischio(int codicePaziente, String nomeFattR) {
		try {
			BufferedWriter writer 
				= new BufferedWriter(
				new FileWriter("Database/Pazienti/" + codicePaziente + "/fattoriRischio.txt", true)); 
			writer.write(nomeFattR + "\n");
			writer.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato dei fattori di rischio del paziente");
		} catch (IOException e) {
			System.out.println("Errore di I/O durante la fuznione di attachFattoreRischio");
		}	
	}
	
	/**
	 * Genera una nuova segnalazione
	 * @param codicePaziente
	 * @param reazAvversa
	 * @param dataReazione
	 * @param medico
	 * @return Ritorna la nuova segnalazione generata
	 */
	public Segnalazione createSegnalazione(int codicePaziente, String reazAvversa, LocalDate dataReazione, Medico medico) {
		//Cerco un codice univoco
		String path = "Database/Segnalazioni/codiciProgressivi.txt";
		int codiceSegnalazione = createCodiceUnivoco(path);
		ReazioneAvversa reazione = getReazioneAvversa(reazAvversa);
		Segnalazione segnalazione = new Segnalazione(codicePaziente, codiceSegnalazione, reazAvversa, dataReazione, medico.getName());
		//Registriamo la segnalazione
		try(BufferedWriter writer 
				= new BufferedWriter(new FileWriter("Database/Segnalazioni/"+codiceSegnalazione+".txt"))){
			LocalDate dataSegn=segnalazione.getDataSegnalazione();
			writer.write(dataSegn.getDayOfMonth()+" "+dataSegn.getMonthValue()+" "+ dataSegn.getYear()+"\n");
			writer.write(dataReazione.getDayOfMonth()+" "+dataReazione.getMonthValue()+" "+ dataReazione.getYear()+"\n");
			writer.write(reazione.getLivGravita()+"\n"+reazione.getNome()+"\n");
			writer.write(String.valueOf(codicePaziente)+"\n");
			writer.write(medico.getName());
		} catch (IOException e) {
			System.out.println("Errore di I/O");
		}
		//Aggiorniamo le referenze
		aggiornaReferenzeSegnalazione(segnalazione, codicePaziente, medico);
		return segnalazione;
	}
	
	/**
	 * Ritorna una lista di tutte le reazioni avverse
	 * @return ArraList di String di tutte le reazioni
	 */
	public ArrayList<String> getAllReazioniAvverse(){
		ArrayList<String> reazioniAvverse = new ArrayList<>();
		//Andiamo a leggere il nome di tutte le razioni avverse registrate nel sistema
		try { 
			File path = new File("Database/ReazioniAvverse/");
			for (File file: path.listFiles()) {
				Scanner reader = new Scanner(file);
				reazioniAvverse.add(reader.nextLine());
				reader.close();
			}
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato delle reazioni Avverse");
		}		
		
		return reazioniAvverse;
	}
	
	/**
	 * Ritorna il Paziente dato il nome
	 * @param nome
	 * @return Paziente richiesto
	 */
	public Paziente getPaziente(int codice) {
		return new Paziente(codice);
	}
	
	/**
	 *  Dato il codice paziente restituisce una lista
	 *  di informazioni sul paziente
	 * @param codice
	 * @return
	 */
	public ArrayList<String> visualizzaInformazioni(int codice) {
		ArrayList<String> result = null;
		if (checkPaziente(codice)) {
			result = new ArrayList<String>();
			String dati="";
			try {
				Scanner reader = new Scanner (new File("Database/Pazienti/"+codice+"/dettagli.txt"));
				dati="Data di nascita: " + reader.nextLine()+"\n";
				dati+="Provincia di nascita: " + reader.nextLine()+"\n";
				result.add(dati);
				dati="";
				reader = new Scanner (new File("Database/Pazienti/"+codice+"/fattoriRischio.txt"));
				while(reader.hasNextLine()) {
					dati+=reader.nextLine()+"\t";
				}
				result.add(dati);
				dati="";
				reader = new Scanner (new File("Database/Pazienti/"+codice+"/vaccinazioni.txt"));
				while(reader.hasNextLine()) {
					dati+=reader.nextLine()+"\n";
				}
				result.add(dati);
				
			} catch (FileNotFoundException e) {
				return null;
			}
		}
		return result;
	}


	
	/**
	 * Ritorna la reazione avversa dato il nome
	 * @param nome
	 * @return Reazioni Avverse, null se fallita
	 */
	public ReazioneAvversa getReazioneAvversa(String nome) {
		return new ReazioneAvversa(nome);
	}
	
	/**
	 * Ritorna una nuova reazione avversa se non era salvata nel database
	 * @param nome
	 * @param livGravita
	 * @param descrizione
	 * @return Reazion Avversa
	 */
	public ReazioneAvversa getReazioneAvversa(String nome, int livGravita, String descrizione) {
		ReazioneAvversa ra = null;
		try {
			BufferedWriter writer 
				= new BufferedWriter(new FileWriter("Database/ReazioniAvverse/" + nome + ".txt")); 
			writer.write(nome + "\n");
			writer.write(String.valueOf(livGravita) + "\n");
			writer.write(descrizione);
			writer.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato");
		} catch (IOException e) {
			System.out.println("Errore di I/O");
		}
		
		ra = getReazioneAvversa(nome);
		return ra;
	}
	
	/**
	 * Crea un nuovo paziente e lo aggiunge nel sistema
	 * @param annoNascita
	 * @param provincia
	 * @param professione
	 * @param medico che crea il paziente
	 * @return codice univoco del paziente, 0 se fallisce
	 */
	public int createPaziente(LocalDate annoNascita, String provincia, String professione, ArrayList<String> result, Medico medico) {
		//Inizializzo tutti i campi necessari e creo il paziente
		String path = "Database/Pazienti/codiciProgressivi.txt";
		int codice = createCodiceUnivoco(path);
		//Creo la nuova cartella per il paziente
		path = "Database/Pazienti/" + String.valueOf(codice);
		File file = new File(path);
		if (file.mkdir() == false) 
			return 0;
		//Creo tutti i file per il paziente
		try {
			BufferedWriter writer= new BufferedWriter(new FileWriter(path + "/dettagli.txt")); 
			writer.write(annoNascita.getDayOfMonth() +" "+ annoNascita.getMonthValue() +" "+ annoNascita.getYear() +"\n");
			writer.write(provincia + "\n");
			writer.write(professione);
			writer.close();
			writer = new BufferedWriter(new FileWriter(path + "/vaccinazioni.txt"));
			for (int i = 0; i < result.size(); i++)
				writer.write(result.get(i) + "\n");
			writer.close();
			writer = new BufferedWriter(new FileWriter(path + "/medico.txt")); 
			writer.write(medico.getName());
			writer.close();
			writer = new BufferedWriter(new FileWriter(path + "/fattoriRischio.txt")); 
			writer.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato per scrivere il nuovo paziente");
			return 0;
		} catch (IOException e) {
			System.out.println("Errore di I/O nella funzione createPaziente");
			return 0;
		}
		return codice;
	}
	
	/**Controlla se dato un codice paziente esso esista
	 * @param codice paziente
	 * @return true/false
	 */
	public boolean checkPaziente(int paziente) {
		//Leggo in codici generati
		int codiceMax=0;
		try {
			Scanner reader = new Scanner(new File("Database/Pazienti/codiciProgressivi.txt"));
			codiceMax = reader.nextInt();
			reader.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato dei codiciProgressivi");
		}
		//Controllo se esiste
		return paziente <= codiceMax;
	}
	
	/**
	 * Ritorna al farmacologo la presenza di avvisi
	 * @return: e' finesettimana, le segnalazioni sono >= 50, 
	 * 			un vaccino ha 5 segnalazioni con gravita superiore a 3
	 */
	public String controllaAvvisi(){
		DayOfWeek friday= DayOfWeek.FRIDAY;
		DayOfWeek saturday= DayOfWeek.SATURDAY;
		String res="";
		//Controlliamo se e' fine settimana
		if(friday.compareTo(LocalDate.now().getDayOfWeek()) == 0 || saturday.compareTo(LocalDate.now().getDayOfWeek()) == 0) 
			res += "Controllare le presenza di nuove segnalazioni!!\n";
		//controlliamo se ci sono almeno 50 avvisi da leggere
		int count = 0;
		try {
			Scanner reader = new Scanner(new File("Database/Farmacologi/Avvisi/soglia50.txt"));
			while (reader.hasNextLine()) {
				reader.nextLine();
				count++;
			}
			reader.close();
			if (count >= 50) {
				res += "Ci sono "+ String.valueOf(count) + " nuove reazioni avverse da leggere\n";
				/*
				FileWriter fw = new FileWriter("Database/Farmacologi/Avvisi/soglia50.txt");
				fw.flush(); fw.close();
				*/
			}
			
			//Controlliamo se qualche vaccino ha totalizzato più di 3 segnalazioni gravi in un mese
			res += checkVaccini();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato delle segnalazioni dei vaccini");
			return null;
		}
		
		return res;
	}
	
	/**Ritorna tutte le segnalazioni fatte da un determinato medico
	 * @param medico
	 * @return stringa di tutte le segnalazioni fatte
	 */
	public ArrayList<Segnalazione> visualizzaSegnalazioni(Medico medico) {
		ArrayList<Segnalazione> res = new ArrayList<>();
		try{
			Scanner readerMedico = new Scanner(new File("Database/Medici/"+medico.getName()+"/segnalazioni.txt"));
			Scanner readerSegnalazioni;
			while(readerMedico.hasNextLine()) {
				int codiceSegnalazione= Integer.parseInt(readerMedico.nextLine());
				readerSegnalazioni = new Scanner(new File("Database/Segnalazioni/"+codiceSegnalazione+".txt"));
				int d =readerSegnalazioni.nextInt(),m =readerSegnalazioni.nextInt(),y =readerSegnalazioni.nextInt();
				LocalDate dataSegn=LocalDate.of(y,m,d);
				d =readerSegnalazioni.nextInt();m =readerSegnalazioni.nextInt();y =readerSegnalazioni.nextInt();
				LocalDate dataReaz=LocalDate.of(y,m,d);
				readerSegnalazioni.nextLine();
				readerSegnalazioni.nextLine();
				String reaz=readerSegnalazioni.nextLine();
				int codice=Integer.parseInt(readerSegnalazioni.nextLine());
				Segnalazione segnalazione= new Segnalazione(codice, codiceSegnalazione, reaz, dataReaz, dataSegn, medico.getName());
				res.add(segnalazione);
				readerSegnalazioni.close();
			}
			readerMedico.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato delle segnalazione del medico");
		}
		return res;
	}
	
	/**
	 * Genera un codice univoco 
	 * @param path dove cercare
	 * @return nuovo codice univoco
	 */
	private int createCodiceUnivoco(String path) {
		int codice = 0;
		try {
			//Leggo il vecchio codice
			Scanner reader= new Scanner(new File(path));
			codice = reader.nextInt() + 1;
			reader.close();
			//Riscrivo quello nuovo
			BufferedWriter writer = new BufferedWriter(new FileWriter(path));
			writer.write(String.valueOf(codice));
			writer.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato del codice univoco");
		} catch (IOException e) {
			System.out.println("Errore di I/O");
		}
		return codice;
	}
	
	/**
	 * Aggiorna le referenze della segnalazione
	 * @param segnalazione
	 * @return true/false
	 */
	private boolean aggiornaReferenzeSegnalazione(Segnalazione segnalazione, int codicePaziente, Medico medico) {
		try{
			//Aggiorniamo le referenze dei vaccini, sedi e provincie
			BufferedWriter writer;
			ReazioneAvversa reazAvv = getReazioneAvversa(segnalazione.getReazAvversa());
			Scanner reader = new Scanner(new File("Database/Pazienti/"+codicePaziente+"/vaccinazioni.txt"));
			LocalDate dataReazione = segnalazione.getDataReazione();
			LocalDate dataBase = dataReazione.minusMonths(2);	//Ho la data di base con cui confrontare
			//Estraiamo tutti i vaccini fatti dal paziente
			while(reader.hasNextLine()) {
				String nomeVaccino = reader.next();
				int d = reader.nextInt();
				int m = reader.nextInt();
				int y = reader.nextInt();
				LocalDate dataVaccinazione = LocalDate.of(y, m, d);
				reader.nextInt();	
				String sede = reader.next();
				String provincia = reader.next();
				//Per gli ultimi vaccini fatti nei due mesi
				if (dataVaccinazione.compareTo(dataBase)>=0 && dataVaccinazione.compareTo(dataReazione)<0) {
					//Aggiorniamo le referenze dei vaccini
					writer= new BufferedWriter(new FileWriter("Database/Vaccini/"+nomeVaccino+"/segnalazioni.txt", true));
					writer.write(String.valueOf(segnalazione.getSegnalazione())+"\n");
					writer.close();
					//Inoltre se la segnalazione e' di gravita superiore a 3, allora aggioriamo "segnalazioni gravi"
					if (reazAvv.getLivGravita() >= 3) {
						writer= new BufferedWriter(new FileWriter("Database/Vaccini/"+nomeVaccino+"/segnalazioniGravi.txt",true));
						writer.write(String.valueOf(segnalazione.getSegnalazione()) + "\n");
						writer.close();
					}
					//Aggiorniamo le referenze della sede
					writer= new BufferedWriter(new FileWriter("Database/Sedi/"+sede+"/segnalazioni.txt", true));
					writer.write(String.valueOf(segnalazione.getSegnalazione())+ "\n");
					writer.close();
					//Aggiorniamo le referenze della provincia
					writer= new BufferedWriter(new FileWriter("Database/Province/"+provincia+"/segnalazioni.txt", true));
					writer.write(String.valueOf(segnalazione.getSegnalazione())+ "\n");
					writer.close();
					//Aggiornare le referenze della "soglia50" per i farmacologi
					writer= new BufferedWriter(new FileWriter("Database/Farmacologi/Avvisi/soglia50.txt", true));
					writer.write(String.valueOf(segnalazione.getSegnalazione())+ "\n");
					writer.close();
				}
				if (reader.hasNextLine())
					reader.nextLine();
			}
			reader.close();
			//Aggiorniamo la referenza per il medico
			writer = new BufferedWriter(
					new FileWriter("Database/Medici/"+medico.getName()+"/segnalazioni.txt", true));
			writer.write(String.valueOf(segnalazione.getSegnalazione())+ "\n");
			writer.close();
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato durante l'aggiornamento delle referenze");
			return false;
		} catch (IOException e) {
			System.out.println("Errore di I/O nella funzione aggiornaReferenzeSegnalazione ");
			return false;
		}
		return true;
	}
	
	/**
	 * Controlla se qualche vaccino ha totalizzato piu di 5 reazioni gravi in un mese
	 * @return il vaccino che ha totalizzato piu di 5 reazioni gravi in un mese, null altrimenti
	 */
	private String checkVaccini() {
		List<Integer> segnalazioni = new ArrayList<>();
		List<Integer> segnalazioniFinali = new ArrayList<>();
		LocalDate base = LocalDate.now().minusMonths(1);
		String res="";
		Scanner reader;
		BufferedWriter writer;
		try {
			File vaccini = new File("Database/Vaccini");
			for (File vaccino: vaccini.listFiles()) {
				segnalazioni.clear();
				segnalazioniFinali.clear();
				//Apriamo il rispettivo file dove leggere e leggiamo
				reader= new Scanner(new File(vaccino.getPath() + "/segnalazioniGravi.txt"));
				while (reader.hasNextLine()) {
					int toSave = reader.nextInt();
					segnalazioni.add(toSave);
					reader.nextLine();
				}
				reader.close();
				//Controlliamo la data di ogni reazione avversa e contiamo
				int count=0;
				
				for (Integer s: segnalazioni) {
					reader= new Scanner(new File("Database/Segnalazioni/" + s +".txt"));
					reader.nextLine(); 	//scartiamo la prima riga
					int d = reader.nextInt(),m = reader.nextInt(),y = reader.nextInt();
					LocalDate v=LocalDate.of(y, m, d);
					if (base.isBefore(v)) {
						count++; 
						segnalazioniFinali.add(s);
					}
					reader.close();
				}
				//Aggiorniamo il file
				writer = new BufferedWriter(new FileWriter(vaccino.getPath() + "/segnalazioniGravi.txt"));
				for (Integer s: segnalazioniFinali) {
					writer.write(String.valueOf(s)+"\n");
				}
				writer.close();
				//Controlliamo in numero di count
				if (count >= 5) {
					res += "Il vaccino " + vaccino.getName() 
						+ " ha " + String.valueOf(count) 
						+ " reazioni avverse gravi in un mese\n";
				}
			}
		}catch (FileNotFoundException e) {
			System.out.println("File non trovato delle segnalazioni gravi del vaccino selezionato");
		} catch (IOException e) {
			System.out.println("Errore di I/O nella funzione checkVaccini");
		}
		return res;
	}
	
	/**Ritorna la stringa creata con la segnalazione se essa rispetta la data
	 * @param Data di base
	 * @param path della segnalazione da leggere
	 * @return Stringa della segnalazione, altrimenti vuoto
	 */
	private Segnalazione getSegnalazione(LocalDate base, String pathSegnalazione, int codiceSegnalazione) {	
		Segnalazione segnalazione=null;
		try(Scanner reader = new Scanner( new File(pathSegnalazione) )){
			int d=reader.nextInt(),m=reader.nextInt(),y=reader.nextInt();
			LocalDate dataSegnalazione=LocalDate.of(y, m, d);
			//Se la data si trova dopo a quella specificata
			if (base == null || dataSegnalazione.compareTo(base)>=0) {
				//Allora inizio a costruire la segnalazione
				d=reader.nextInt(); m=reader.nextInt(); y=reader.nextInt();
				LocalDate dataReazione = LocalDate.of(y, m, d);
				reader.nextLine();
				reader.nextLine();
				String reazioneAvversa = reader.nextLine();
				int codicePaziente =  Integer.parseInt(reader.nextLine());
				String medico = reader.nextLine();
				segnalazione = new Segnalazione(codicePaziente, codiceSegnalazione, reazioneAvversa, dataReazione, dataSegnalazione, medico);
			}
		} catch (FileNotFoundException e) {
			System.out.println("File non trovato durante la lettura delle segnalazioni");
		}
		return segnalazione;
	}
	
}
