package it.iisgubbio.testi.Doppie;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Doppie extends Application{
	
	TextField tfFrase= new TextField();
	Label lRisultato=new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Label lFrase=new Label("frase");
		Button bContaDoppie=new Button("conta doppie");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lFrase, 0, 0);
		griglia.add(tfFrase, 1,0);
		griglia.add(bContaDoppie, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Doppie");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bContaDoppie.setOnAction(e -> contaDoppie());
		
	}
	
	public void contaDoppie() {
		String frase=tfFrase.getText();
		int contaDoppie=0;
		char caratteri[]=frase.toCharArray();
		for(int i=0 ; i<caratteri.length-1; i++ ){
			if(caratteri[i]==caratteri[i+1]) {
				contaDoppie=contaDoppie+1;
			}
		}
		lRisultato.setText(""+contaDoppie);
	}
		

	
	public static void main(String[] args) {
		launch(args);
	}

}
