package it.univr.elaborato.core;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import it.univr.elaborato.altreClassi.Model;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AnalisiDiBase {

	public static void analisi(Stage stage) {
		GridPane root = Main.setStage(stage, "Analisi di base");
		
		Button segnPerVacc = new Button   ("Quante segnalazioni per vaccino");
		Button segnGravInSett = new Button("Quante segnalazioni gravi in settimana");
		Button segnPerProv = new Button   ("Quante segnalazioni per provincia");
		Button segnPerSede = new Button   ("Quante segnalazioni per sede di vaccinazione");
		
		root.add(segnPerVacc, 2, 1);
		root.add(segnGravInSett, 2, 2);
		root.add(segnPerProv, 2, 3);
		root.add(segnPerSede, 2, 4);

		segnPerVacc.setOnAction(event -> {
			stage.hide();
			segnalazioneSceltaVaccino(new Stage());	
		});

		segnGravInSett.setOnAction(event -> {
			stage.hide();
			segnalazioneInSettimana(new Stage());
		});

		segnPerProv.setOnAction(event -> {
			stage.hide();
			segnalazioneSceltaProvincia(new Stage());
		});

		segnPerSede.setOnAction(event -> {
			stage.hide();
			segnalazionePerSede(new Stage());
		});
	}

	private static void segnalazionePerSede(Stage stage) {
		GridPane subRoot = Main.setStage(stage, "Quante segnalazioni per sede");
		
		subRoot.add(new Label("Scegli sede: "), 0, 0);
		
		Button conferma = new Button("Terminato il controllo");
		subRoot.add(conferma, 1, 2);
		
		conferma.setOnAction(event -> {
			stage.hide();
		});
		
		ArrayList<String> sedeList = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader("Database/Sedi/sedi.txt"))) {
			String line;
			while((line = reader.readLine()) != null)
				sedeList.add(line);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			Main.alertError("Errore file", "Non ho trovato Database/Sedi/sedi.txt");
		} catch (IOException e) {
			e.printStackTrace();
			Main.alertError("Errore di I/O", null);
		}
		
		ChoiceBox<String> sedeChoice = new ChoiceBox<>(FXCollections.observableArrayList(sedeList));
		subRoot.add(sedeChoice, 0, 1);
		
		Label sede = new Label();
		sede.setVisible(false);
		
		Label sedeScelta = new Label();
		subRoot.add(sedeScelta, 1, 1);
		
		sedeChoice.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				sede.setText(sedeList.get(newValue.intValue()));
				sedeScelta.setText(Model.getInstance().segnalazioniPerSede(sede.getText()).size() + "");
			}
			
		});
		
	}

	private static void segnalazioneSceltaProvincia(Stage stage) {
		GridPane subRoot = Main.setStage(stage, "Quante segnalazioni per provincia");
		
		subRoot.add(new Label("Scegli provincia: "), 0, 0);
		
		Button conferma = new Button("Terminato il controllo");
		subRoot.add(conferma, 1, 2);
		
		conferma.setOnAction(event -> {
			stage.hide();
		});
		
		ArrayList<String> provinceList = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader("Database/Province/province.txt"))) {
			String line;
			while((line = reader.readLine()) != null)
				provinceList.add(line);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			Main.alertError("Errore file", "Non ho trovato Database/Province/province.txt");
		} catch (IOException e) {
			e.printStackTrace();
			Main.alertError("Errore di I/O", null);
		}
		
		ChoiceBox<String> provinciaChoice = new ChoiceBox<>(FXCollections.observableArrayList(provinceList));
		subRoot.add(provinciaChoice, 0, 1);
		
		Label prov = new Label();
		prov.setVisible(false);
		
		Label provScelta = new Label();
		subRoot.add(provScelta, 1, 1);
		
		provinciaChoice.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				prov.setText(provinceList.get(newValue.intValue()));
				provScelta.setText(Model.getInstance().segnalazioniPerProvincia(prov.getText()).size() + "");
			}
			
		});
		
	}

	private static void segnalazioneInSettimana(Stage stage) {
		GridPane subRoot = Main.setStage(stage, "Quante segnalazioni gravi in settimana");
		
		Button conferma = new Button("Terminato il controllo");
		subRoot.add(conferma, 1, 7);
		
		conferma.setOnAction(event -> {
			stage.hide();
		});
		
		subRoot.add(new Label("Antinfluenzale"), 0, 1);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("antinfluenzale", LocalDate.now().minusDays(7)).size() + ""), 1, 1);
		
		subRoot.add(new Label("Astrazeneca"), 0, 2);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("astrazeneca", LocalDate.now().minusDays(7)).size() + ""), 1, 2);
		
		subRoot.add(new Label("Moderna"), 0, 3);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("moderna", LocalDate.now().minusDays(7)).size() + ""), 1, 3);
		
		subRoot.add(new Label("Pfizer"), 0, 4);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("pfizer", LocalDate.now().minusDays(7)).size() + ""), 1, 4);
		
		subRoot.add(new Label("Sinovac"), 0, 5);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("sinovac", LocalDate.now().minusDays(7)).size() + ""), 1, 5);
		
		subRoot.add(new Label("Sputnik"), 0, 6);
		subRoot.add(new Label(Model.getInstance()
				.segnalazioniGraviPerVaccino("sputnik", LocalDate.now().minusDays(7)).size() + ""), 1, 6);
		
	}

	private static void segnalazioneSceltaVaccino(Stage stage) {
		GridPane subRoot = Main.setStage(stage, "Quante segnalazioni per vaccino");
		
		subRoot.add(new Label("Scegli vaccino: "), 0, 0);
		
		Button finito = new Button("Terminato il controllo");
		subRoot.add(finito, 2, 2);
		
		ArrayList<String> vaxs = new ArrayList<>();
		vaxs.add("Antinfluenzale"); 
		vaxs.add("Astrazeneca");
		vaxs.add("Moderna");
		vaxs.add("Pfizer");
		vaxs.add("Sinovac");
		vaxs.add("Sputnik");
		
		ChoiceBox<String> sceltaVax = new ChoiceBox<>(FXCollections.observableArrayList(vaxs));
		subRoot.add(sceltaVax, 0, 1);
		
		Label vax = new Label();
		vax.setVisible(false);
		
		Label label = new Label("0");
		subRoot.add(label, 1, 1);
		
		sceltaVax.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				vax.setText(vaxs.get(newValue.intValue()));
				label.setText(Model.getInstance().segnalazioniPerVaccino(vax.getText()).size() + "");
			}
			
		});
		
		finito.setOnAction(event -> {
			stage.hide();
		});
	}

}
