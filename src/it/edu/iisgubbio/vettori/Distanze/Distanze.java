package it.edu.iisgubbio.vettori.Distanze;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Distanze extends Application {
	
	TextField tfNumeri = new TextField();
	Label lRisultatoDistanze = new Label();
	Label lRisultatoSufInsuf = new Label();
	
	
	public void start(Stage finestra) throws Exception {
		
		Button bGen = new Button("gen");
		Button bDist = new Button("dist");
		Button bSufInsuf= new Button("sufinsuf");
		
		GridPane griglia = new GridPane();
		
		griglia.add(bGen, 0, 0);
		griglia.add(tfNumeri, 1, 0);
		griglia.add(bDist, 0, 1);
		griglia.add(lRisultatoDistanze, 1, 1);
		griglia.add(bSufInsuf, 0, 2);
		griglia.add(lRisultatoSufInsuf, 1, 2);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Distanze");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bGen.setOnAction(e -> genera());
	    bDist.setOnAction(e -> calcolaDistanze());
	    bSufInsuf.setOnAction(e -> calcolaSufInsuf());
	}
	
	public void genera() {
		 int generato;
		 String elenco="";
		 for(int i=0 ; i<10; i++ ) {
			generato=(int)(1+Math.random()*10);
		    if(i>0) {
		    	elenco=elenco+" ";
		    }
		    elenco=elenco+generato;	
		 }
		 tfNumeri.setText(elenco);
		
	}
	
	public void calcolaDistanze() {
		
		double somma=0;
		int media=0;
		double risultato;
		String testo=tfNumeri.getText() ;
		String vettore[] = testo.trim().split(" ");
			
		for(int i=0 ; i<vettore.length; i++ ) {
			int n= Integer.parseInt(vettore[i]);
			somma= somma+n;
		}
		media=(int)Math.round(somma/vettore.length);
	    risultato=Math.round(media);
	    
	    int distanza=0;
	    String elencoDistanze="";
	    for(int i=0 ; i<vettore.length; i++ ) {
	    	int n= Integer.parseInt(vettore[i]);
	    	if (n<media) {
	    		distanza=media-n;
	    	}else {
	    		distanza=n-media;
	    	}
	    	elencoDistanze= elencoDistanze+distanza+" ";
	    }
	    lRisultatoDistanze.setText(elencoDistanze);

	}
	
	public void calcolaSufInsuf() {
		String testo=tfNumeri.getText() ;
		String vettore[] = testo.trim().split(" ");
		String elencoSuf="";
		    for(int i=0 ; i<vettore.length; i++ ) {
		    	int n= Integer.parseInt(vettore[i]);
		    	if(n>=6) {
		    		elencoSuf=elencoSuf+"S ";
		    	}else {
		    		elencoSuf=elencoSuf+"I ";
		    	}
		    } 
		    lRisultatoSufInsuf.setText(""+elencoSuf);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
}
