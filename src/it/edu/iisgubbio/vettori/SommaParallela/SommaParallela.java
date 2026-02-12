package it.edu.iisgubbio.vettori.SommaParallela;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SommaParallela extends Application{
	
	TextField tf1= new TextField();
	TextField tf2= new TextField();
	TextField tf3= new TextField();
	Label lRisultato= new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Button bSomma= new Button("somma");
		
		GridPane griglia = new GridPane();
		
		griglia.add(tf1, 0, 0);
		griglia.add(tf2, 0, 1);
		griglia.add(tf3, 0, 2);
		griglia.add(bSomma, 0, 3);
		griglia.add(lRisultato, 0, 4);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Distanze");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bSomma.setOnAction(e -> somma());
		
	}
	
	public void somma() {
		int somma=0;
		String testo1=tf1.getText() ;
		String vettore1[] = testo1.trim().split(" ");
		for(int i=0 ; i<vettore1.length; i++ ) {
			int n= Integer.parseInt(vettore1[i]);
		}
		String testo2=tf2.getText() ;
		String vettore2[] = testo2.trim().split(" ");
		for(int i=0 ; i<vettore2.length; i++ ) {
			int n= Integer.parseInt(vettore2[i]);
		}
		String testo3=tf3.getText() ;
		String vettore3[] = testo3.trim().split(" ");
		for(int i=0 ; i<vettore3.length; i++ ) {
			int n= Integer.parseInt(vettore3[i]);
		}
		if(vettore1.length==vettore2.length && vettore2.length== vettore3.length) {
			for(int i=0 ; i<vettore3.length; i++ ) {
				int n= Integer.parseInt(vettore3[i]);
				somma=
			}
		}else {
			lRisultato.setText("errore");
		}
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
