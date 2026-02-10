package it.univr.elaborato.core;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import it.univr.elaborato.altreClassi.Model;
import it.univr.elaborato.soggetti.Medico;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class InserimentoPaziente {
	
	private static ArrayList<String> result = new ArrayList<>();
	private static DatePicker[] dates;
	
	/**
	 *Si gestisce l'inserimento di un nuovo paziente
	 *@param stage
	 */
	public static void inserimentoPaziente(Stage stage, Medico medico) {
		GridPane root = Main.setLongStage(stage, "Inserimento dati paziente");
		
		DatePicker annoDiNascita = new DatePicker();
		root.add(new Label("Anno di nascita:"), 0, 0);
		root.add(annoDiNascita, 1, 0);
		
		root.add(new Label("Provincia:"), 0, 1);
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
		root.add(provinciaChoice, 1, 1);
		
		Label prov = new Label();
		prov.setVisible(false);
		
		provinciaChoice.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				prov.setText(provinceList.get(newValue.intValue()));
			}
			
		});
		
		TextField professione = new TextField();
		root.add(new Label("Professione:"), 0, 2);
		root.add(professione, 1, 2);
		
		root.add(new Label("Numero dosi: "), 0, 3);
		TextField numDosi = new TextField();
		root.add(numDosi, 1, 3);
		
		CheckBox pazienteFumatore = new CheckBox("Paziente fumatore");
		CheckBox pazienteIperteso = new CheckBox("Paziente iperteso");
		CheckBox pazienteSovrappeso = new CheckBox("Paziente sovrappeso");
		CheckBox pazienteFragile = new CheckBox("Paziente fragile");
		root.add(pazienteFumatore, 0, 4);
		root.add(pazienteIperteso, 1, 4);
		root.add(pazienteSovrappeso, 0, 5);
		root.add(pazienteFragile, 1, 5);
		
		Button conferma = new Button("Conferma");
		root.add(conferma, 3, 6); 
		
		conferma.setOnAction(event -> {
			if (annoDiNascita.getValue() == null)
				Main.alertError("Errore inserimento", "Non hai inserito la data");
			else if (annoDiNascita.getValue().isAfter(LocalDate.now()))
				Main.alertError("Errore inserimento", "Non è possibile selezionare una data nel futuro");
			else if (prov.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito la provincia");
			else if (professione.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito la professione");
			else if (Integer.parseInt(numDosi.getText()) < 0 || Integer.parseInt(numDosi.getText()) > 4) {
				Main.alertError("Errore inserimento", "Numero dosi non accettato");
			} else {
				stage.hide();
				Stage secondStage = new Stage();
				GridPane secondRoot = Main.setMiniStage(secondStage, "Vaccinazioni");
				dates = new DatePicker[Integer.parseInt(numDosi.getText()) + 1];
				dates[0] = annoDiNascita;
				
				/*
				 * Dato che per ora le sedi sono solo in provincia di Verona
				 * farò questo assegnamento MA
				 * abbiamo deciso di lasciare un input che potrebbe servire
				 * in futuro se mai potesse essere utile (una nuova funzionalità)
				 */
				for (int i = 0; i < Integer.parseInt(numDosi.getText()); i++) {
					nuovoStage(new Stage(), i, "Verona");
				}
				
				Button conf = new Button("Conferma");
				secondRoot.add(conf, 4, 4);
				
				conf.setOnAction(e -> {
					boolean accett = true;
					for (int i = 0; i < dates.length - 1 && accett; i++) {
						if (dates[i].getValue().isAfter(dates[i + 1].getValue()))
							accett = false;
					}
					
					secondStage.hide();
					
					if (! accett) {
						Main.alertError("Inserimento date", "Inserimento date errate");
					} else {
						int codicePaziente = Model.getInstance()
								.createPaziente(annoDiNascita.getValue(), 
										prov.getText(), 
										professione.getText(),
										result,
										medico);
						Main.alert("Codice Paziente","Il codice del nuovo paziente è:   " + codicePaziente);

						if (pazienteFumatore.isSelected())
							Model.getInstance().attachFattoreRischio(codicePaziente, pazienteFumatore.getText());
						if (pazienteIperteso.isSelected())
							Model.getInstance().attachFattoreRischio(codicePaziente, pazienteIperteso.getText());
						if (pazienteSovrappeso.isSelected())
							Model.getInstance().attachFattoreRischio(codicePaziente, pazienteSovrappeso.getText());
						if (pazienteFragile.isSelected())
							Model.getInstance().attachFattoreRischio(codicePaziente, pazienteFragile.getText());
					}
				});
			}
		});
	}

	private static void nuovoStage(Stage stage, int i, String prov) {
		GridPane root = Main.setLongStage(stage, "Dose " + (i + 1));
		
		root.add(new Label("Vaccino"), 0, 0);
		ArrayList<String> vaxs = new ArrayList<>();
		vaxs.add("Antinfluenzale"); 
		vaxs.add("Astrazeneca");
		vaxs.add("Moderna");
		vaxs.add("Pfizer");
		vaxs.add("Sinovac");
		vaxs.add("Sputnik");
		
		ChoiceBox<String> sceltaVax = new ChoiceBox<>(FXCollections.observableArrayList(vaxs));
		root.add(sceltaVax, 0, 1);
		
		Label vax = new Label();
		vax.setVisible(false);
		
		sceltaVax.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				vax.setText(vaxs.get(newValue.intValue()));
			}
			
		});
		
		root.add(new Label("Data vaccinazione"), 1, 0);
		DatePicker date = new DatePicker();
		root.add(date, 1, 1);
		
		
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
		
		root.add(new Label("Sede vaccinazione"), 2, 0);
		ChoiceBox<String> sedeChoice = new ChoiceBox<>(FXCollections.observableArrayList(sedeList));
		root.add(sedeChoice, 2, 1);
		
		Label sede = new Label();
		sede.setVisible(false);
		
		sedeChoice.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				sede.setText(sedeList.get(newValue.intValue()));
			}
			
		});
		
		Button conferma = new Button("Conferma");
		root.add(conferma, 2, 2);
		
		conferma.setOnAction(event -> {
			dates[i + 1] = date;
			result.add(vax.getText() + " " 
							+ date.getValue().getDayOfMonth() + " "
							+ date.getValue().getMonthValue() + " "
							+ date.getValue().getYear() + " " 
							+ (i + 1) + " " 
							+ sede.getText() + " "
							+ prov);
			stage.hide();
		});
	}
}
