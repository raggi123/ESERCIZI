package it.edu.iisgubbio.numeri.Tabellina;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Tabellina extends Application{
	TextField tfNumero= new TextField();
	Label lRisultato =new Label();
	
	public void start(Stage finestra) throws Exception {
		Button pulsante= new Button("pulsante");
		
		GridPane griglia = new GridPane();
		
		griglia.add(tfNumero, 0, 0);
		griglia.add(pulsante, 0, 1);
		griglia.add(lRisultato, 0, 2);
		
		pulsante.setOnAction(e -> eseguiTabellina());
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Hello World!");
	    finestra.setScene(scena);
	    finestra.show();
	}
	
	public void eseguiTabellina() {
		
		int n;
		int i = Integer.parseInt(tfNumero.getText());
	    String sequenza = ""+i;
	    for(n=2; n <= 10; n=n+1) {
		   sequenza = sequenza + ", " + n*i;
	   }
	   
	   lRisultato.setText(sequenza);
			
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
