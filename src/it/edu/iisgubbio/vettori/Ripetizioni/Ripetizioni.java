package it.edu.iisgubbio.vettori.Ripetizioni;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ripetizioni extends Application {
	TextField tfNumeri= new TextField();
	Label lRisultatoRipetizioni= new Label();
	Label lRisultatoMaxValoriRip= new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lNumeri= new Label("numeri");
		Label lRipetizioni= new Label("ripetizioni");
		Label lMaxValoriRip= new Label("MaxValoriRip");
		Button bRipetizioni= new Button("ripetizioni");
		
GridPane griglia = new GridPane();
		
		griglia.add(lNumeri, 0, 0);
		griglia.add(tfNumeri, 1,0 );
		griglia.add(bRipetizioni, 0, 1);
		griglia.add(lRipetizioni, 0, 2);
		griglia.add(lMaxValoriRip, 0, 3);
		griglia.add(lRisultatoRipetizioni, 1, 2);
		griglia.add(lRisultatoMaxValoriRip, 1, 3);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Distanze");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bRipetizioni.setOnAction(e -> calcolaRipetizioni());
	}
	
	public void calcolaRipetizioni() {
		
		int cont=0;
		String testo=tfNumeri.getText() ;
		String vettore[] = testo.split(" ");
		lRisultatoRipetizioni.setText("no");
		for(int i=0 ; i<vettore.length; i++ ) {
			for(int k=i+1 ; i<vettore.length; i++ ) {
				int n1= Integer.parseInt(vettore[i]);
				int n2= Integer.parseInt(vettore[k]);
				if(n1==n2) {
					cont=cont+1;
				} 	
		    }
		}	
		if(cont>0) {
			lRisultatoRipetizioni.setText("si");
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
