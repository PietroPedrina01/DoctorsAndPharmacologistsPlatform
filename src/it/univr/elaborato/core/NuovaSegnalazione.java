package it.univr.elaborato.core;

import java.time.LocalDate;
import java.util.ArrayList;

import it.univr.elaborato.altreClassi.Model;
import it.univr.elaborato.altreClassi.ReazioneAvversa;
import it.univr.elaborato.soggetti.Medico;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class NuovaSegnalazione {
	private static ReazioneAvversa reazavv;

	public void inserimentoSegnalazioni(Stage stage, Medico medico) {
		GridPane root = Main.setLongStage(stage, "Inserimento segnalazione");
		
		root.add(new Label("Paziente: "), 0, 0);
		root.add(new Label("Reazione avversa: "), 0, 1);
		root.add(new Label("Data reazione avversa: "), 0, 2);
		
		TextField paziente = new TextField();
		root.add(paziente, 1, 0);
		
		ArrayList<String> reazioniAvverse = Model.getInstance().getAllReazioniAvverse();
		reazioniAvverse.add("Altro");
		
		ChoiceBox<String> scelte 
			= new ChoiceBox<>(FXCollections.observableArrayList(reazioniAvverse));
		
		root.add(scelte, 1, 1);
		
		Label reaz = new Label();
		reaz.setVisible(false);
		
		scelte.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				reaz.setText(reazioniAvverse.get(newValue.intValue()));
				if (! reaz.getText().equals("Altro")) {
					reazavv = Model.getInstance().getReazioneAvversa(reaz.getText());
				}
			}
			
		});
		
		DatePicker calendar = new DatePicker();
		root.add(calendar, 1, 2);
		
		Button conferma = new Button("Conferma");
		root.add(conferma, 2, 3);
		
		conferma.setOnAction(event -> {
			if (paziente.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito il paziente");
			else if (! Model.getInstance().checkPaziente(Integer.parseInt(paziente.getText())))
				Main.alertError("Errore inserimento", "Il paziente non esiste");
			else if (reaz.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito la reazione avversa");
			else if (calendar.getValue() == null)
				Main.alertError("Errore inserimento", "Non hai inserito la data");
			else if (calendar.getValue().isBefore(Model.getInstance().getPaziente(Integer.parseInt(paziente.getText())).getNascita()))
				Main.alertError("Errore data", "Il paziente non era ancora nato");
			else if (calendar.getValue().isAfter(LocalDate.now()))
				Main.alertError("Errore data", "Data non ancora disponibile");
			else {
				if (reaz.getText().equals("Altro")) 
					nuovaReazione(new Stage(), paziente, calendar, medico);	
				
				if (reazavv != null)
					Model.getInstance().createSegnalazione(Integer.parseInt(paziente.getText()), 
														   reazavv.getNome(), 
														   calendar.getValue(), 
														   medico);
				stage.hide();
			}
		});
		
	}

	private void nuovaReazione(Stage stage, TextField paziente, DatePicker calendar, Medico medico) {
		GridPane root = Main.setLongStage(stage, "Inserimento nuova reazione");
		root.add(new Label("Nome: "), 0, 0);
		root.add(new Label("Livello di gravità: "), 0, 1);
		root.add(new Label("Descrizione generale: "), 0, 2);
		
		TextField nome = new TextField();
		root.add(nome, 1, 0);
		
		ChoiceBox<Integer> livGrav = new ChoiceBox<>();
		ArrayList<Integer> livs = new ArrayList<>();
		for (int i = 1; i <= 5; i++)
			livs.add(i);
		livGrav.getItems().addAll(livs);
		root.add(livGrav, 1, 1);
		
		Label liv = new Label();
		liv.setVisible(false);
		
		livGrav.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				liv.setText(livs.get(newValue.intValue()).toString());
			}
			
		});
		
		TextField descrizione = new TextField();
		root.add(descrizione, 1, 2);
		
		Button conferma = new Button("Conferma tutto");
		root.add(conferma, 2, 2);
		
		conferma.setOnAction(event -> {
			if (nome.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito il nome della reazione");
			else if (descrizione.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito un'adeguata descrizione");
			else {
				stage.hide();
				reazavv = Model.getInstance().getReazioneAvversa(nome.getText(), 
																Integer.parseInt(liv.getText()), 
																descrizione.getText());
				
				Model.getInstance().createSegnalazione(Integer.parseInt(paziente.getText()), 
																		reazavv.getNome(),
																		calendar.getValue(),
																		medico);
	
			}
		});
	}
}
