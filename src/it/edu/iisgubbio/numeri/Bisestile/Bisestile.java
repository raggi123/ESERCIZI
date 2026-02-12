package it.edu.iisgubbio.numeri.Bisestile;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Bisestile extends Application{
	TextField tfAnno= new TextField();
	Label lRisultato= new Label();
	
	@Override
	public void start(Stage finestra) {
		Label lAnno= new Label("anno");
		Button bBisestile= new Button("Bisestile");
		
		GridPane griglia = new GridPane();
		
		 griglia.add(lAnno, 0, 0);
		 griglia.add(tfAnno, 1, 0);
		 griglia.add(bBisestile, 0, 1,2,1);
		 griglia.add(lRisultato, 0, 2,2,1);
		
		 bBisestile.setMaxWidth(Integer.MAX_VALUE);
		 lRisultato.setMaxWidth(Integer.MAX_VALUE);
		 
		 griglia.setVgap(20);
		 griglia.setHgap(10);
		 griglia.setPadding(new Insets(30,30,30,30));
		 
		 bBisestile.setOnAction(e -> controllaBisestile());
		 
		Scene scena = new Scene(griglia);
		 
		 finestra.setTitle("Bisestile");
		 finestra.setScene(scena);
		 finestra.show();
		
	}
	
	private void controllaBisestile(){
		double anno=Double.parseDouble(tfAnno.getText());
		if (anno%4==0) {
			//multiplo di 4
			if (anno%100==0) {
				//multiplo di 4 e di 100
				if (anno%400==0) {
					//multiplo di 400 di 100 e di 4
					lRisultato.setText("si");
				}else {
					//è multiplo di 4, di 100 ma non di 400
					lRisultato.setText("no");
				}	
			}else {
				//non è multiplo di 100 ma è multiplo di 4
				lRisultato.setText("si");
			}
		}else {
			//non è multiplo di 4
			lRisultato.setText("no");
		}	
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}


