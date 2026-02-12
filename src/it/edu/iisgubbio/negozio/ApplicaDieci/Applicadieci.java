package it.edu.iisgubbio.negozio.ApplicaDieci;

import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Applicadieci extends Application{
	TextField tfPrezzo = new TextField();
	CheckBox cbSconto = new CheckBox("sconto10%");
	Label lRisultato = new Label();
	@Override
	public void start(Stage finestra) {
		 Label lPrezzo = new Label("prezzo");
		 Button bCalcola =new Button("calcola");
		 
		 
		 GridPane griglia = new GridPane();
		 
		 griglia.add(lPrezzo, 0, 0);
		 griglia.add(tfPrezzo, 1, 0);
		 griglia.add(cbSconto, 1, 1);
		 griglia.add(bCalcola, 0, 2,2,1);
		 griglia.add(lRisultato, 0,3,2, 1);
		 
		 bCalcola.setMaxWidth(Integer.MAX_VALUE);
		 lRisultato.setMaxWidth(Integer.MAX_VALUE);
		
		 griglia.setVgap(20);
		 griglia.setHgap(10);
		 griglia.setPadding(new Insets(30,30,30,30));
		 
		 bCalcola.setOnAction(e -> calcola());

		 Scene scena = new Scene(griglia);
		 
		 finestra.setTitle("Applica 10");
		 finestra.setScene(scena);
		 finestra.show();
	}
	private void calcola(){
		double prezzo=Double.parseDouble(tfPrezzo.getText());
		if (cbSconto.isSelected()) {
		double sconto= prezzo*10/100;
		lRisultato.setText(""+(prezzo-sconto));
		}else {
			lRisultato.setText(""+prezzo);
			
		}
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	
	
	
	
	

}
