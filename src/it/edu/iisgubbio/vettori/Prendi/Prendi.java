package it.edu.iisgubbio.vettori.Prendi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Prendi extends Application {
	
	TextField tfElenco= new TextField();
	TextField tfPosizione= new TextField();
	Label lRisultato=new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lElenco=new Label("elenco");
		Label lPosizione = new Label("posizione");
		Button bPrendi = new Button("prendi");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lElenco, 0, 0);
		griglia.add(lPosizione, 0, 1);
		griglia.add(tfElenco, 1, 0);
		griglia.add(tfPosizione, 1, 1);
		griglia.add(bPrendi, 0, 2);
		griglia.add(lRisultato, 1, 2);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Prendi");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bPrendi.setOnAction(e -> prendi());
	}
	
	public void prendi() {
		int posizione= Integer.parseInt(tfPosizione.getText());
		String testo=tfElenco.getText() ;
		String parti[] = testo.split(",");
		lRisultato.setText(parti[posizione]);
		
		
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
