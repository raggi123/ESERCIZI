package it.edu.iisgubbio.verifiche;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class RaggiLorenzo extends Application {
	TextField tfSpesa= new TextField();
	CheckBox cbSconto = new CheckBox("sconto5%");
	Label lRisultato= new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lSpesa = new Label("                                      SPESA");
		Button bSpesaScontata= new Button("Spesa scontata");
		Label lFascia1=new Label("1)   50$-100$ sconto è del 15% sulla cifra tra 50 e 100 -7.5$");
		Label lFascia2=new Label("2)  >100$-200$ sconto è del 15% sulla cifra tra 50 e 100 -20$");
		Label lFascia3=new Label("3)  >200$ sconto è del 15% sulla cifra superiori a 200 ");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lSpesa, 0, 0);
		griglia.add(tfSpesa, 0, 1);
		griglia.add(lFascia1, 0, 2);
		griglia.add(lFascia2, 0, 3);
		griglia.add(lFascia3, 0, 4);
		griglia.add(cbSconto, 0, 5);
		griglia.add(bSpesaScontata, 0, 6);
		griglia.add(lRisultato, 0, 7);
		
		lSpesa.setId("spesa");
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		scena.getStylesheets().add("it/edu/iisgubbio/verifiche/RaggiLorenzo.css");

		
		
		finestra.setTitle("SPESA NEGOZIO");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bSpesaScontata.setOnAction(e -> spesaScontata());
	}
	
	public void spesaScontata() {
		double prezzo = Double.parseDouble(tfSpesa.getText());
		double sconto=1;
		double cifra;
		double scontoCifra;
		double spesaScontata=0;
		if (prezzo<=50) {
			prezzo=prezzo;
		}
		if (prezzo>50 && prezzo<=100) {
			cifra=prezzo-50;
			scontoCifra=((cifra/100)*15);
		    spesaScontata=prezzo-scontoCifra;
		   }
		if (prezzo>100 && prezzo<=200) {
			cifra=prezzo-100;
			scontoCifra=((cifra/100)*20);
		    spesaScontata=prezzo-scontoCifra-7.5;
		}
	    if (prezzo>200) {
	    	    cifra=prezzo-200;
			scontoCifra=((cifra/100)*22);
		    spesaScontata=prezzo-scontoCifra-20-7.5;
	    }
	    
	    if (cbSconto.isSelected()) {
	    		spesaScontata=spesaScontata-5;
	    }
	    lRisultato.setText(""+spesaScontata);
	   
	    
			
			
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
