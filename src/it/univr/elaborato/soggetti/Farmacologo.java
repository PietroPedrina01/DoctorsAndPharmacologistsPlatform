package it.univr.elaborato.soggetti;

import java.util.ArrayList;

import it.univr.elaborato.altreClassi.Model;
import it.univr.elaborato.core.AnalisiDiBase;
import it.univr.elaborato.core.Main;
import it.univr.elaborato.core.VisualizzaPaziente;
import it.univr.elaborato.core.VisualizzazioneSegnalazioni;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class Farmacologo implements Job {
	
	private String name;

	public Farmacologo(String name) {
		this.name=name;
	}
	
	/**
	 * Crea la finestra per il farmacologo
	 * @param stage
	 * @param farmacologo
	 */
	public static void farmacologiScene(Stage stage, Job farmacologo) {
		GridPane root = Main.setLongStage(stage, "Farmacologi");
		
		Button visualizzaSegnalazioni = new Button("   Visualizza \n segnalazioni");
		root.add(visualizzaSegnalazioni, 1, 1);
		
		visualizzaSegnalazioni.setOnAction(event -> {
			VisualizzazioneSegnalazioni.visualizzaSegnalazioniFarmacologo(new Stage());
		});
		
		Button analisi = new Button("  Analisi \n di base");
		root.add(analisi, 3, 1);
		
		analisi.setOnAction(event -> {
			AnalisiDiBase.analisi(new Stage());
		});
		
		if (Model.getInstance().controllaAvvisi() != null
				&& Model.getInstance().controllaAvvisi() != "") {
			Alert alert = new Alert(AlertType.INFORMATION);
			alert.initStyle(StageStyle.TRANSPARENT);
			alert.setTitle("Casella di informazioni");
			alert.setHeaderText("Ho un avviso per te");
			alert.setContentText(Model.getInstance().controllaAvvisi());
			
			alert.showAndWait();
		}
		
		Button faseControllo = new Button(" Proposta \n controllo");
		root.add(faseControllo, 5, 1);
		
		faseControllo.setOnAction(event -> {
			controllo(new Stage(), farmacologo);
		});
		
		Button visualizzaControlli = new Button(" Visualizza \n  controlli");
		root.add(visualizzaControlli, 7, 1);
		
		visualizzaControlli.setOnAction(event -> {
			visualizzaControlli(new Stage());
		});
		
		Button visualizzaPaziente = new Button("  Visualizza \n   paziente");
		root.add(visualizzaPaziente, 9, 1);
		
		visualizzaPaziente.setOnAction(event -> {
			VisualizzaPaziente.inserisciCodice(new Stage());
		});
		
	}

	private static void visualizzaControlli(Stage stage) {
		GridPane root = Main.setLongStage(stage, "Visualizza controlli");
		
		ArrayList<String> controlli = Model.getInstance().visualizzareTuttiControlli();
		
		for (int i = 0; i < controlli.size(); i++) {
			root.add(new Label(controlli.get(i)), 1, i);
		}
	}

	private static void controllo(Stage stage, Job farmacologo) {
		GridPane root = Main.setStage(stage, "Fase controllo");
		
		root.add(new Label("Vaccino: "), 0, 1);
		root.add(new Label("Descrizione: "), 0, 2);
		
		ArrayList<String> vaxs = new ArrayList<>();
		vaxs.add("Antinfluenzale"); 
		vaxs.add("Astrazeneca");
		vaxs.add("Moderna");
		vaxs.add("Pfizer");
		vaxs.add("Sinovac");
		vaxs.add("Sputnik");
		
		Label vax = new Label();
		vax.setVisible(false);
		
		ChoiceBox<String> sceltaVax = new ChoiceBox<>(FXCollections.observableArrayList(vaxs));
		root.add(sceltaVax, 1, 1);
		
		sceltaVax.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {

			public void changed(ObservableValue<? extends Number> ov, Number value, Number newValue) {
				vax.setText(vaxs.get(newValue.intValue()));
			}
			
		});
		
		TextField descrizione = new TextField();
		
		root.add(descrizione, 1, 2);
		
		Button conferma = new Button("Conferma");
		root.add(conferma, 2, 3);
		
		conferma.setOnAction(event -> {
			if (vax.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai selezionato alcun vaccino");
			else if (descrizione.getText().isEmpty())
				Main.alertError("Errore inserimento", "Non hai inserito un'adeguata descrizione");
			else {
				Model.getInstance().appendControllo(vax.getText(), descrizione.getText(), (Farmacologo) farmacologo);
				stage.hide();
			}
		});
	}
	
	/**Ritorna il nome del farmacologo
	 *@return nome
	 */
	public String getName() {
		return name;
	}
}