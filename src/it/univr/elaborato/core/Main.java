package it.univr.elaborato.core;

import it.univr.elaborato.soggetti.Farmacologo;
import it.univr.elaborato.soggetti.Job;
import it.univr.elaborato.soggetti.JobFactory;
import it.univr.elaborato.soggetti.Medico;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.control.Label;



public class Main extends Application {
	
	protected static String jobString = new String();
	
	/**
	 * Gestisce la scelta iniziale dell'utente (medico o farmacologo)
	 * @param stage
	 */
	private void medicoVsFarmacologo(Stage stage) {
		
		GridPane root = setStage(stage, "Scelta lavoro");
		
		root.add(new Label("Clicca sul tuo lavoro: "), 0, 1);
		
		Button medico = new Button("Medico");
		root.add(medico, 1, 1);
		
		Button farmacologo = new Button("Farmacologo");
		root.add(farmacologo, 2, 1);
		
		Button conferma = new Button("Conferma");
		root.add(conferma, 2, 3);
		
		medico.setOnAction(event -> {
			jobString = "Medici";
			conferma.setOnAction(evento -> {
				stage.hide();
				Login.login(new Stage());
			});
		});
		
		farmacologo.setOnAction(event -> {
			jobString = "Farmacologi";
			conferma.setOnAction(evento -> {
				stage.hide();
				Login.login(new Stage());
			});
		});
		
		conferma.setOnAction(evento ->
			alertError("Problema con la selezione", "Non hai selezionato il tuo lavoro")
		);
	}
	
	/**
	 * Istanzia la scelta tra medico e farmacologo
	 * @param stage
	 * @param usernameString
	 */
	protected static void jobScene(Stage stage, String usernameString) {
		
		JobFactory lavoro = new JobFactory();
		
		if (jobString.equals("Medici")) {
			Job medico = lavoro.getJob(usernameString, "Medico");
			Medico.mediciScene(new Stage(), medico);
		} else {
			Job farmacologo = lavoro.getJob(usernameString, "Farmacologo");
			Farmacologo.farmacologiScene(new Stage(), farmacologo);
		}
	}
	
	/**
	 * Serve per costruire uno stage 500x250
	 * @param stage
	 * @param title
	 * @return
	 */
	public static GridPane setLongStage(Stage stage, String title) {
		stage.initStyle(StageStyle.UTILITY);
		stage.setTitle(title);

		GridPane root = new GridPane();
		root.setHgap(10);
		root.setVgap(10);
		
		Scene scene = new Scene(root, 500, 250);
        stage.setScene(scene);
		stage.show();
		
		return root;
	}
	
	/**
	 * Crea una finestra utile per vari contesti di avvertimento dell'utente che non siano errori
	 * @param headerText
	 * @param contentText
	 */
	public static void alert(String headerText, String contentText) {
		Alert errorAlert = new Alert(AlertType.INFORMATION);
		errorAlert.initStyle(StageStyle.TRANSPARENT);
		if (headerText != null)
			errorAlert.setHeaderText(headerText);
		if (contentText != null)
			errorAlert.setContentText(contentText);
		errorAlert.showAndWait();
	}
	
	/**
	 * Crea una finestra di errore
	 * @param headerText
	 * @param contentText
	 */
	public static void alertError(String headerText, String contentText) {
		Alert errorAlert = new Alert(AlertType.ERROR);
		errorAlert.initStyle(StageStyle.TRANSPARENT);
		if (headerText != null)
			errorAlert.setHeaderText(headerText);
		if (contentText != null)
			errorAlert.setContentText(contentText);
		errorAlert.showAndWait();
	}
	
	/**
	 * Serve per costruire uno stage di 400x250
	 * @param stage
	 * @param title
	 * @return
	 */
	public static GridPane setStage(Stage stage, String title) {
		stage.initStyle(StageStyle.UTILITY);
		stage.setTitle(title);

		GridPane root = new GridPane();
		root.setHgap(10);
		root.setVgap(10);
		
		Scene scene = new Scene(root, 400, 250);
        stage.setScene(scene);
		stage.show();
		
		return root;
	}
	
	public static GridPane setMiniStage(Stage stage, String title) {
		stage.initStyle(StageStyle.UTILITY);
		stage.setTitle(title);

		GridPane root = new GridPane();
		root.setHgap(10);
		root.setVgap(10);
		
		Scene scene = new Scene(root, 150, 100);
        stage.setScene(scene);
		stage.show();
		
		return root;
	}
	
	public static GridPane setBigStage(Stage stage, String title) {
		stage.initStyle(StageStyle.UTILITY);
		stage.setTitle(title);

		GridPane root = new GridPane();
		root.setHgap(10);
		root.setVgap(10);
		
		/*
		ScrollPane s1 = new ScrollPane();
		s1.setPrefSize(120, 120);

		s1.vvalueProperty().addListener(new ChangeListener<Number>() {
			public void changed(ObservableValue<? extends Number> ov,
					Number old_val, Number new_val) {
				System.out.println(new_val.intValue());
			}
		});
		root.getChildren().add(s1);
		*/
		
		Scene scene = new Scene(root, 1275, 650);
		stage.setScene(scene);
		stage.show();

		return root;
	}
	
	
	@Override
	public void start(Stage primaryStage){
		medicoVsFarmacologo(primaryStage);
	}
	
	public static void main(String[] args){
		launch(args);
	}
	
}

