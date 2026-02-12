package it.edu.iisgubbio.rompicapi.IndovinaIlNumero;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class IndovinaIlNumero extends Application{
	Label lNumero = new Label("numero");
	Label lRisultato = new Label("?");
	TextField tNumero = new TextField();
	Button bProva = new Button("prova");
	int x = (int)(1+Math.random()*100);
	
	public void start(Stage finestra) throws Exception {
		GridPane griglia = new GridPane();
		griglia.add(lNumero, 0, 0);
		griglia.add(tNumero, 1 ,0);
		griglia.add(bProva, 0, 1, 2, 1);
		griglia.add(lRisultato, 0, 2, 2, 2);
		bProva.setMaxWidth(Integer.MAX_VALUE);
		lRisultato.setMaxHeight(Integer.MAX_VALUE);
		lRisultato.setPrefHeight(50);
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		Scene scena = new Scene(griglia);
	    //scena.getStylesheets().add("it/edu/iisgubbio/matematica/SecondoGrade.css");
	    griglia.setId("griglia");
	    lRisultato.setId("principale");
		finestra.setTitle("Indovina!");
		finestra.setScene(scena);
		finestra.show();	
		bProva.setOnAction(e -> eseguiProva());	
	}
	public void eseguiProva(){
		int n = Integer.parseInt(tNumero.getText());
		if(n == x) {
			lRisultato.setText("Corretto!");
		} else {
			if(n>x) {
				lRisultato.setText("ritenta con un numero minore");
			}else {
				lRisultato.setText("ritenta con un numero maggiore");{
				}
			}	
		}
	}
	public static void main(String[] args) {
		launch(args);
	}
}