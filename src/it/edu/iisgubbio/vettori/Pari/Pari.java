package it.edu.iisgubbio.vettori.Pari;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Pari extends Application{
	TextField tfElenco= new TextField();
	Label lRisultato = new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lElenco= new Label("elenco");
		Button bPari = new Button("pari");
		
GridPane griglia = new GridPane();
		
		griglia.add(lElenco, 0, 0);
		griglia.add(tfElenco, 1, 0);
		griglia.add(bPari, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Prendi");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bPari.setOnAction(e -> pari());
		
	}
	
	public void pari() {
		int risultato=0;
		String testo=tfElenco.getText() ;
		String vettore[] = testo.split(",");
		for(int i=0 ; i<vettore.length; i++ ){
		    int n= Integer.parseInt(vettore[i]);
		    if(n%2==0) {
		    	
		    }
		    
	    }
	
	}
		
	
	public static void main(String[] args) {
		launch(args);
	}

}
