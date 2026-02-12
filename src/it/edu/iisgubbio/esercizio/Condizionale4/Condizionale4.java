package it.edu.iisgubbio.esercizio.Condizionale4;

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

public class Condizionale4 extends Application{
	RadioButton rbCaffè =new RadioButton("CAFFè 0.80$");
	RadioButton rbSucco=new RadioButton("SUCCO D'ARANCIA 1.10$");
	RadioButton rbProsecco= new RadioButton("PROSECCO 2.05$");
	TextField tfTazze=new TextField();
	CheckBox cbServizio= new CheckBox("servizio al tavolo");
	CheckBox cbRiconsegnareVuoti= new CheckBox("riconsegnare vuoti");
    Label lRisultato= new Label();
    
	@Override
	public void start(Stage finestra) {
		Label lBevande= new Label("Bevande");
		Label lTazzeEBicchieri=new Label("Tazze e Bicchieri");
		Button bCalcola= new Button("calcola");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lBevande, 0, 0);
		griglia.add(rbCaffè, 0, 1);
		griglia.add(rbSucco, 0, 2);
		griglia.add(rbProsecco, 0, 3);
		griglia.add(lTazzeEBicchieri,0,4,2,1);
		griglia.add(tfTazze,0, 5);
		griglia.add(cbServizio, 1, 5);
		griglia.add(cbRiconsegnareVuoti, 1, 6);
		griglia.add(bCalcola, 0, 8,2,1);
		griglia.add(lRisultato, 0, 9,2,1);
		
		bCalcola.setMaxWidth(Integer.MAX_VALUE);
		lRisultato.setMaxWidth(Integer.MAX_VALUE);
		
		griglia.setVgap(20);
		griglia.setHgap(20);
		griglia.setPadding(new Insets(30,30,30,30));
		
		bCalcola.setOnAction(e -> calcolaSpesa());
		
        Scene scena = new Scene(griglia);
		
		finestra.setTitle("condizionale");
		finestra.setScene(scena);
		finestra.show();
	}
	 private void calcolaSpesa(){
		 double spesa=0;
		 double sconto;
		 if (rbCaffè.isSelected()) {
			 spesa=spesa+0.80;
		 }else {
		 }
		 
	 }
	public static void main(String[] args) {
		launch(args);
    }
}
