package it.univr.elaborato.core;

import java.util.ArrayList;

import it.univr.elaborato.altreClassi.Model;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class VisualizzaPaziente {
	
	
	public static void inserisciCodice(Stage stage) {
		GridPane secondRoot = Main.setMiniStage(new Stage(), "Inserimento codice");
		secondRoot.add(new Label("Inserisci codice paziente"), 0, 0);
		TextField codicePaziente = new TextField();
		secondRoot.add(codicePaziente, 0, 1);
		Button conferma = new Button("Conferma");
		secondRoot.add(conferma, 0, 2);
		conferma.setOnAction(e -> {
			VisualizzaPaziente.visualizzaInfo(new Stage(), Integer.parseInt(codicePaziente.getText()));
		});
		
		conferma.setOnAction(event -> {
			if (codicePaziente.getText().isEmpty())
				Main.alertError("Errore inserimento", "Codice paziente non inserito");
			else
				visualizzaInfo(new Stage(), Integer.parseInt(codicePaziente.getText()));
		});
	}

	public static void visualizzaInfo(Stage stage, int codice) {
		GridPane root = Main.setLongStage(stage, "Info paziente: " + codice);
		
		ArrayList<String> info = Model.getInstance().visualizzaInformazioni(codice);
		
		for (int i = 0; i < info.size(); i++) {
			root.add(new Label(info.get(i)), 0, i);
		}
		
		
	}

}
