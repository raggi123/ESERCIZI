package it.edu.iisgubbio.testi.Palindromo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Palindromo extends Application {
	
	TextField tfTesto= new TextField();
	Label lRisultato=new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Label lTesto=new Label("testo");
		Button bProva=new Button("prova");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lTesto, 0, 0);
		griglia.add(tfTesto, 1,0);
		griglia.add(bProva, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Fibonacci");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bProva.setOnAction(e -> provaPalindromo());
		
	}
	
	public void provaPalindromo() {
		String x=(tfTesto.getText());
		String z="";
		char caratteri[]=x.toCharArray();
		
		for(int i=caratteri.length-1 ; i>=0; i-- ){
			z=z+caratteri[i];
		}
		if (x.equals(z)) {
			lRisultato.setText("è un palindromo");
		}else {
			lRisultato.setText("non è un palindromo");
		}        
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
