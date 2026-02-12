package it.edu.iisgubbio.numeri.Vedremo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Vedremo extends Application {
	TextField tfNumero =new TextField();
	Label lRisultato = new Label();
	
	
	
	public void start(Stage finestra) throws Exception {
		
		Label lNumero = new Label("numero");
		Button bPrimi = new Button("!");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lNumero, 0, 0);
		griglia.add(tfNumero, 1,0);
		griglia.add(bPrimi, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("primi");
	    finestra.setScene(scena);
	    finestra.show();
		
	    bPrimi.setOnAction(e -> calcolaPrimi());
	}

	
	public void calcolaPrimi() {
		int numero, contatore;
		   numero = Integer.parseInt(tfNumero.getText());
		   for(contatore = 2; contatore < numero; contatore++) {
		      if(numero%contatore == 0) {
		         lRisultato.setText("Il numero non è primo");
		      } else {
		         lRisultato.setText("Il numero è primo!");
				
			}
				
	}
	}
		
			
	
	
	public static void main(String[] args) {
		launch(args);
	}
}
	


