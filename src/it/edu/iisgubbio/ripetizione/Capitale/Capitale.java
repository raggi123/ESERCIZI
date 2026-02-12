package it.edu.iisgubbio.ripetizione.Capitale;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Capitale extends Application{
	TextField tfCapitale= new TextField();
	TextField tfTasso= new TextField();
	TextField tfAnni= new TextField();
	Label lRisultato= new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lCapitale= new Label("capitale");
		Label lTasso= new Label("tasso");
		Label lAnni= new Label("anni");
		Button bCFinale=new Button("c.finale");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lCapitale, 0, 0);
		griglia.add(lTasso, 0, 1);
		griglia.add(lAnni, 0, 2);
		griglia.add(tfCapitale, 1, 0);
		griglia.add(tfTasso, 1, 1);
		griglia.add(tfAnni, 1, 2);
		griglia.add(bCFinale, 0, 3);
		griglia.add(lRisultato, 1, 3);
		
		bCFinale.setOnAction(e -> capitaleFinale());
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("capitale finale");
	    finestra.setScene(scena);
	    finestra.show();
		
	}
	public void capitaleFinale() {

		double capitale = Double.parseDouble(tfCapitale.getText());
		double tasso = Double.parseDouble(tfTasso.getText());
		int anni = Integer.parseInt(tfAnni.getText());
		double interessiDellAnno;

		for(int n=1; n <= anni; n=n+1) {
			interessiDellAnno = capitale*tasso/100;
			capitale=interessiDellAnno+capitale;
		   }
		    lRisultato.setText(""+capitale);
	}

	public static void main(String[] args) {
		launch(args);
	}
}
