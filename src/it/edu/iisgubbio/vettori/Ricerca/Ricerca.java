package it.edu.iisgubbio.vettori.Ricerca;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class Ricerca extends Application {
	
	TextField tfElenco= new TextField();
	TextField tfNumero= new TextField();
	Label lRisultato = new Label();
	Label lRisultatoMax = new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Label lElenco= new Label("elenco");
		Label lNumero= new Label("numeri");
		Button bCerca = new Button("cerca");
		Button bMax = new Button("max");

		GridPane griglia = new GridPane();
		
		griglia.add(lElenco, 0, 0);
		griglia.add(lNumero, 0, 1);
		griglia.add(tfElenco, 1, 0);
		griglia.add(tfNumero, 1, 1);
		griglia.add(bCerca, 0, 2);
		griglia.add(bMax, 0, 3);
		griglia.add(lRisultato, 1, 2);
		griglia.add(lRisultatoMax, 1, 3);
		
		
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Ricerca");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bCerca.setOnAction(e -> cerca());
	    bMax.setOnAction(e -> max());
    }
	
	public void cerca() {
		int numero = Integer.parseInt(tfNumero.getText());
		String testo=tfElenco.getText() ;
		String vettore[] = testo.split(" ");
		for(int i=0 ; i<vettore.length; i++ ) {
			int n= Integer.parseInt(vettore[i]);
			if (numero==n) {
				lRisultato.setText("si");
				break;
			}else {
				lRisultato.setText("no");
			}

		}
		    
	}
	
	public void max() {
		
		String testo=tfElenco.getText() ;
		String vettore[] = testo.split(" ");
		int max=Integer.parseInt(vettore[0]);
		for(int i=1 ; i<vettore.length; i++ ) {
			int n= Integer.parseInt(vettore[i]);
			if (n>max) {
				max=n;
			}
		}
		lRisultatoMax.setText(""+max);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
}
