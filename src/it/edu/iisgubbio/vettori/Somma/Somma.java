package it.edu.iisgubbio.vettori.Somma;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Somma extends Application {
	TextField tfNumeri= new TextField();
	Label lRisultato = new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lNumeri= new Label("numeri");
		Button bSomma = new Button("+");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lNumeri, 0, 0);
		griglia.add(tfNumeri, 1, 0);
		griglia.add(bSomma, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Prendi");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bSomma.setOnAction(e -> somma());
	 
	}
	
	public void somma() {
		int risultato=0;
		String testo=tfNumeri.getText() ;
		String vettore[] = testo.split(",");
		for(int i=0 ; i<vettore.length; i++ ){
			int n = Integer.parseInt(vettore[i]);
			risultato= risultato+n;
			lRisultato.setText(""+risultato);
			
			
			
		}
		
	}
	public static void main(String[] args) {
		launch(args);
	}

}
