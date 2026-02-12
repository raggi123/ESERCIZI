package it.edu.iisgubbio.testi.Mescola;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Mescola extends Application{

	TextField tfFrase= new TextField();
	Label lRisultato=new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Label lFrase=new Label("frase");
		Button bMescola=new Button("Mescola");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lFrase, 0, 0);
		griglia.add(tfFrase, 1,0);
		griglia.add(bMescola, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Mescola");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bMescola.setOnAction(e -> mescola());
	}
	
	public void mescola() {
		String frase=tfFrase.getText();
		char caratteri[]=frase.toCharArray();
		char appoggio;
		for(int i=0 ; i<caratteri.length; i++ ){
			//int posto1 = (int)(Math.random()*caratteri.length);
			int posto1=i;
			int posto2 = (int)(Math.random()*caratteri.length);
		    appoggio=caratteri[posto1];
		    caratteri[posto1]=caratteri[posto2];
		    caratteri[posto2]=appoggio;
		}
		String stringa =new String(caratteri);
		lRisultato.setText(stringa);
		
		
		

	}
	public static void main(String[] args) {
		launch(args);
	}

}
