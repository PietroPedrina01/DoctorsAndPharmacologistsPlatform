package it.univr.elaborato.soggetti;

import it.univr.elaborato.core.InserimentoPaziente;
import it.univr.elaborato.core.Main;
import it.univr.elaborato.core.NuovaSegnalazione;
import it.univr.elaborato.core.VisualizzaPaziente;
import it.univr.elaborato.core.VisualizzazioneSegnalazioni;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

//Creiamo una classe concreta che implementa l'interfaccia Job
public class Medico implements Job {
	
	public void create() {
		System.out.println(/* */);
	}

	private String username;
	
	public Medico(String username) {
		this.username = username;
		// this.username = "Pietro Pedrina";
	}
	
	/**
	 * Crea la finestra per il medico
	 * @param stage
	 * @param medico
	 */
	public static void mediciScene(Stage stage, Job medico) {
		GridPane root = Main.setStage(stage, "Medici");
		
		Button inserireSegnalazioni = new Button("    Inserisci \n segnalazione");
		root.add(inserireSegnalazioni, 1, 1);
		
		Button visualizzaSegnalazioni = new Button("   Visualizza \n segnalazioni");
		root.add(visualizzaSegnalazioni, 3, 1);
		
		Button inserirePaziente = new Button(" Inserisci \n paziente");
		root.add(inserirePaziente, 5, 1);
		
		Button visualizzaPaziente = new Button("  Visualizza \n   paziente");
		root.add(visualizzaPaziente, 7, 1);
		
		inserireSegnalazioni.setOnAction(event -> {
			NuovaSegnalazione sig = new NuovaSegnalazione();
			sig.inserimentoSegnalazioni(new Stage(), (Medico) medico);
		});
		
		visualizzaSegnalazioni.setOnAction(event -> {
			VisualizzazioneSegnalazioni.visualizzaSegnalazioniMedico(new Stage(), (Medico) medico);
		});
		
		inserirePaziente.setOnAction(event ->
			InserimentoPaziente.inserimentoPaziente(new Stage(), (Medico) medico)
		);
		
		visualizzaPaziente.setOnAction(event ->{
			VisualizzaPaziente.inserisciCodice(new Stage());
		});
	}
	
	public String getName() {
		return username;
	}
}