package it.univr.elaborato.core;

import java.util.List;

import it.univr.elaborato.altreClassi.Model;
import it.univr.elaborato.altreClassi.Segnalazione;
import it.univr.elaborato.soggetti.Medico;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class VisualizzazioneSegnalazioni {
	
	/**
	 *  Fa scegliere al farmacologo la data per visualizzare le segnalazioni
	 * @param stage
	 */
	public static void visualizzaSegnalazioniFarmacologo(Stage stage) {
			
		GridPane root = Main.setMiniStage(stage, "Visualizza segnalazioni");
		
		DatePicker date = new DatePicker();
		root.add(date, 0, 1);
		
		date.setOnAction(event -> {
			if (date.getValue() == null) {
				Main.alertError("Errore inserimento", "Devi inserire una data");
			} else {
				visualizzaDate(new Stage(), date);	
			}
		});
		
	}
	
	/**
	 *  Serve al farmacologo per visualizzare le segnalazioni in base alla data scelta 
	 * @param stage
	 * @param date
	 */
	private static void visualizzaDate(Stage stage, DatePicker date) {
		GridPane root = Main.setBigStage(stage, "Visualizza segnalazioni");
		
		List<Segnalazione> data = Model.getInstance().allSegnalazioni(date.getValue());
		
		if (data.isEmpty())
			root.add(new Label("Nessuna segnalazione disponibile"), 2, 2);
		
		else {
			printVisualizza(root, data);
		}
		
	}

	/**
	 *  Serve al medico per visualizzare le segnalazioni
	 * @param stage
	 * @param medico
	 */
	public static void visualizzaSegnalazioniMedico(Stage stage, Medico medico) {
		
		GridPane root = Main.setBigStage(stage, "Visualizza segnalazioni");
		
		printVisualizza(root, Model.getInstance().visualizzaSegnalazioni(medico));
	}
	
	/**
	 *  Serve per avere una stampa "pulita" dei dati
	 * @param root
	 * @param data
	 */
	private static void printVisualizza(GridPane root, List<Segnalazione> data) {
		int index = 7;
		int max = data.size();
		int indexMax = max / index == 0 ? (max % index) : ((max % index) + 1);
		for (int i = 0; i < indexMax; i++) 
			for (int j = 0; j < index; j++) 
				if (((index*i + j) < max) && (data.get(index*i + j) != null))
					root.add(new Label(data.get(index*i + j).toString()), j, i);
	}

}
