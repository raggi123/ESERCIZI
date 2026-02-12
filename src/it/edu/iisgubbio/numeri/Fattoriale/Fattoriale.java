package it.edu.iisgubbio.numeri.Fattoriale;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Fattoriale extends Application {
	
	TextField tfNumero =new TextField();
	Label lRisultato = new Label();
	
	
	
	public void start(Stage finestra) throws Exception {
		
		Label lNumero = new Label("numero");
		Button bFattoriale = new Button("!");
		
		
		GridPane griglia = new GridPane();
		
		griglia.add(lNumero, 0, 0);
		griglia.add(tfNumero, 1,0);
		griglia.add(bFattoriale, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Fattoriale");
	    finestra.setScene(scena);
	    finestra.show();
		
	    bFattoriale.setOnAction(e -> calcolaFattoriale());
	}
	
	
	public void calcolaFattoriale() {
		
		int numero = Integer.parseInt(tfNumero.getText());
		int fattoriale=1;
		
		for(int n=1; n <= numero; n=n+1) {
			fattoriale=fattoriale*n;
		}	
		 lRisultato.setText(""+fattoriale);		
	}
	public static void main(String[] args) {
		launch(args);
	}
}
	


