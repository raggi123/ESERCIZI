package it.edu.iisgubbio.negozio.Sconto;

import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Sconto extends Application {
	 TextField tfPrezzo = new TextField();
	 TextField tfNpezzi = new TextField();
	 TextField tfSconto = new TextField();
	 Label lRisultatoTotale = new Label();
	 Label lRisultatoScontato = new Label();


	@Override
	public void start(Stage finestra) {
		 Label lPrezzo = new Label("prezzo");
		 Label lNpezzi = new Label("n.pezzi");
		 Label lSconto = new Label("sconto");
		 Button bCalcola = new Button("calcola");
		 Label lTotale = new Label("totale");
		 Label lScontato = new Label("prezzo");


		 GridPane griglia = new GridPane();

		 griglia.add(lPrezzo, 0, 0);
		 griglia.add(lNpezzi, 0, 1);
		 griglia.add(lSconto, 0, 2);
		 griglia.add(tfPrezzo, 1, 0);
		 griglia.add(tfNpezzi, 1, 1);
		 griglia.add(tfSconto, 1, 2);
		 griglia.add(bCalcola, 0, 3,2,1);
		 griglia.add(lTotale, 0, 4);
		 griglia.add(lScontato, 0, 5);
		 griglia.add(lRisultatoTotale, 1, 4);
		 griglia.add(lRisultatoScontato, 1, 5);
		 
	     lTotale.setId("totale");
	     lScontato.setId("scontato");
	     lRisultatoTotale.setId("risultatototale");
	     lRisultatoScontato.setId("risultatoscontato");
	     bCalcola.setId("calcola");

		 bCalcola.setMaxWidth(Integer.MAX_VALUE);

		 griglia.setVgap(20);
		 griglia.setHgap(10);
		 griglia.setPadding(new Insets(30,30,30,30));

		 bCalcola.setOnAction(e -> calcolaRisultati());

		 Scene scena = new Scene(griglia);
		 scena.getStylesheets().add("it/edu/iisgubbio/negozio/sconto/sconto.css");


		 finestra.setTitle("Sconto");
		 finestra.setScene(scena);
		 finestra.show();
	}
	private void calcolaRisultati(){
		double prezzo;
		double npezzi;
		double sconto;
		double totale;
		double scontato;
		double scontocalcolato;
		String sPrezzo;
		String sNpezzi;
		String sSconto;
		sPrezzo = tfPrezzo.getText();
		sNpezzi = tfNpezzi.getText();
		sSconto = tfSconto.getText();
		prezzo=Double.parseDouble(sPrezzo);
		npezzi=Double.parseDouble(sNpezzi);
		sconto=Double.parseDouble(sSconto);
		totale=(prezzo*npezzi);
		scontocalcolato=((totale/100)*sconto);
		scontato=(totale-scontocalcolato);
		lRisultatoTotale.setText(""+totale);
		lRisultatoScontato.setText(""+scontato);


	 }
	public static void main(String[] args) {
		launch(args);
	}
}