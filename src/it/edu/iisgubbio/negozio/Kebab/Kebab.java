package it.edu.iisgubbio.negozio.Kebab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Kebab extends Application{
	Label lTotale=new Label();
	RadioButton rbPollo= new RadioButton("pollo 3.00€");
	RadioButton rbMaiale= new RadioButton("maiale 3.50€");
	RadioButton rbAgnello= new RadioButton("agnello 4.00€");
	CheckBox cbInsalata= new CheckBox("insalata 0.50€");
	CheckBox cbCipolla= new CheckBox("cipolla 0.50€");
	RadioButton rbMaionese= new RadioButton("maionese 0.40€");
	RadioButton rbSenape= new RadioButton("senape 0.70€");
	RadioButton rbHarissa= new RadioButton("harissa 0.55€");
	
	
	@Override
	public void start(Stage finestra) {
		
		Label lCarne=new Label("carne");
		Label lVerdure=new Label("verdure");
		Label lSalse=new Label("salse");
		Button bTotale=new Button("totale");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lCarne, 0, 0);
		griglia.add(rbPollo, 0, 1);
		griglia.add(rbMaiale, 0, 2);
		griglia.add(rbAgnello,0, 3);
		griglia.add(lVerdure, 0, 5);
		griglia.add(cbInsalata, 0, 6);
		griglia.add(cbCipolla, 0,7);
		griglia.add(lSalse, 0, 8);
		griglia.add(rbMaionese, 0, 9);
		griglia.add(rbSenape, 0, 10);
		griglia.add(rbHarissa, 0, 11 );
		griglia.add(bTotale, 0, 12);
		griglia.add(lTotale,0, 13);
		
		griglia.setVgap(20);
		griglia.setHgap(20);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);

		finestra.setTitle("Equazioni Secondo Grado");
		finestra.setScene(scena);
		finestra.show();

		bTotale.setOnAction(e -> calcolaTotale());
		
	}
	private void calcolaTotale(){
		double totale=0;
		if (rbPollo.isSelected()) {
			totale=totale+3;
		}else {
			if (rbMaiale.isSelected()) {
				totale=totale+3.50;
			}else {
				if (rbAgnello.isSelected()) { 
				    totale=totale+4;
				}
			}
		}
			
        if (rbMaionese.isSelected()) {
				totale=totale+0.40;
		}else {
			if (rbSenape.isSelected()) {
				totale=totale+0.70;
			}else {
				if (rbHarissa.isSelected()) { 
					    totale=totale+0.55;
			    }
			}
		}
	
	
	    if (cbInsalata.isSelected()) {
	    	totale=totale+0.50;
	    }
	    if(cbCipolla.isSelected()) {
	    	totale=totale+0.50;
	    }
	    lTotale.setText(""+totale);
	}
	public static void main(String[] args) {
		launch(args);
}

}
