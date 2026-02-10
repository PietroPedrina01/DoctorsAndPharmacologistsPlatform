package it.univr.elaborato.core;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Login {
	
	/**
	 * Gestisce il login richiamando metodi per l'autenticazione
	 * @param stage
	 */
	protected static void login(Stage stage) {

		GridPane root = Main.setStage(stage, "Login");

		TextField username = new TextField();
		root.add(new Label("User:"), 0, 0);
		root.add(username, 1, 0);

		PasswordField password = new PasswordField();
		root.add(new Label("Password:"), 0, 1);
		root.add(password, 1, 1);

		TextField tpf = new TextField();
		root.add(tpf, 1, 1);

		Button login = new Button("Login");
		root.add(login, 2, 2);

		CheckBox checkBox = new CheckBox("Show/Hide\npassword");
		root.add(checkBox, 1, 2);

		tpf.managedProperty().bind(checkBox.selectedProperty());
		tpf.visibleProperty().bind(checkBox.selectedProperty());
		password.managedProperty().bind(checkBox.selectedProperty().not());
		password.visibleProperty().bind(checkBox.selectedProperty().not());

		tpf.textProperty().bindBidirectional(password.textProperty());
		
		password.setOnKeyPressed(
				new EventHandler<KeyEvent>() {
					
					public void handle(KeyEvent t) {
						if (t.getCode() == KeyCode.ENTER) {
							control(password.getText(), username.getText(), stage);
						}	
					}
		});

		login.setOnAction(event -> {
			control(password.getText(), username.getText(), stage);
		});
	}
	
	/**
	 * Gestisce il corretto controllo della password
	 * @param passwordString
	 * @param usernameString
	 * @param stage
	 */
	private static void control(String passwordString, String usernameString, Stage stage) {
		if (passwordOk(usernameString, encryptPassword(passwordString, usernameString))) {
			stage.hide();
			Main.jobScene(new Stage(), usernameString);
		}
	}
	
	/**
	 * Verifica la correttezza della password inserita
	 * @param usernameString
	 * @param encryptedPassword
	 * @return true/false
	 */
	private static boolean passwordOk(String usernameString, String encryptedPassword) {
		try (BufferedReader reader = new BufferedReader(new FileReader("Database/" + Main.jobString + "/" + usernameString + "/password.txt"))) {
			String correctPasswordString = reader.readLine();
			if (! encryptedPassword.equals(correctPasswordString)) {
				Main.alertError("Input non valido", "Password errata ma puoi riprovare");
				return false;
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			Main.alertError("Input non valido", "Dato il tuo user non ho trovato il tuo file");
			return false;
		} catch (IOException e) {
			e.printStackTrace();
			Main.alertError("Errore di I/O", null);
			return false;
		}
		return true;
	}

	/**
	 * Funzione hash per la password
	 * @param passwordString
	 * @param usernameString
	 * @return hashing della password
	 */
	private static String encryptPassword(String passwordString, String usernameString) {
		String encryptedPassword = null;  
		try {  
			/* MessageDigest instance for MD5. */  
			MessageDigest m = MessageDigest.getInstance("MD5");  

			/* Add plain-text password bytes to digest using MD5 update() method. */  
			m.update(((String) passwordString).getBytes());  

			/* Convert the hash value into bytes */   
			byte[] bytes = m.digest();  

			/* The bytes array has bytes in decimal form. Converting it into hexadecimal format. */  
			StringBuilder s = new StringBuilder();

			for(int i = 0; i< bytes.length; i++)
				s.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));  


			encryptedPassword = s.toString(); 

		} catch (NoSuchAlgorithmException e) {  
			e.printStackTrace();  
		}

		return encryptedPassword;
	}

}
