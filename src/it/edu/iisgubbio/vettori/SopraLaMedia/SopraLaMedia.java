package it.edu.iisgubbio.vettori.SopraLaMedia;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SopraLaMedia extends Application{
	TextField tfVoti= new TextField();
	Label lRisultatoMedia= new Label();
	Label lRisultatoQuantiSopra = new Label();
	Label lRisultatoValoriSopra = new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lVoti= new Label("voti");
		Label lMedia = new Label("media");
		Label lQuantiSopra = new Label("#sopra");
		Label lValoriSopra = new Label("valori sopra");
		Button bCalcolaMedia= new Button("calcola");
		
		
		GridPane griglia = new GridPane();
		
		
		griglia.add(lVoti, 0, 0);
		griglia.add(lMedia, 0, 2);
		griglia.add(lQuantiSopra, 0, 3);
		griglia.add(lValoriSopra, 0, 4);
		griglia.add(tfVoti, 1, 0);
		griglia.add(lRisultatoMedia, 1, 2);
		griglia.add(lRisultatoQuantiSopra, 1, 3);
		griglia.add(lRisultatoValoriSopra, 1, 4);
		griglia.add(bCalcolaMedia, 0, 1);
	
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Ricerca");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bCalcolaMedia.setOnAction(e -> calcolaMedia());
	    
	}
	
	public void calcolaMedia() {
		
		double somma =0;
		double media;
		String testo=tfVoti.getText() ;
		String vettore[] = testo.split(" ");
		double []voti= new double[vettore.length];
		
		for(int i=0 ; i<vettore.length; i++ ) {
			voti[i]= Integer.parseInt(vettore[i]);
			somma= somma+voti[i];
		}
		media= somma/vettore.length;
		lRisultatoMedia.setText(""+media);
		
	    int count=0;
		for(int i=0 ; i<vettore.length; i++ ) {
			if(voti[i]>media) {
				count=count+1;
			}
		}
		lRisultatoQuantiSopra.setText(""+count);
		
		String sopra="";
		for(int i=0 ; i<vettore.length; i++ ) {	
			if(voti[i]>media) {
				sopra=sopra+voti[i]+" ";
			}
		}
		lRisultatoValoriSopra.setText(sopra);
		
			
		
			
		
		
	}
	
	
	
	public static void main(String[] args) {
		launch(args);
	}

}
