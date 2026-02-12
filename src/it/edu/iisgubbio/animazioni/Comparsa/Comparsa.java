package it.edu.iisgubbio.animazioni.Comparsa;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Comparsa extends Application{
	
	Label lEtichetta = new Label("");
	Button bVia = new Button("Via");
	Timeline timer;
	String tempo= "#";
	
	public void start(Stage finestra) throws Exception {
		
		GridPane griglia = new GridPane();
		
		griglia.add(lEtichetta, 0, 0);
		griglia.add(bVia, 0, 1);
		griglia.setPadding(new Insets(50, 50, 50, 50));
		griglia.setHgap(10);
		griglia.setVgap(20);
		
		Scene scena = new Scene(griglia);
		
		finestra.setScene(scena);
		finestra.setTitle("Timer");
		finestra.show();
		
		bVia.setOnAction(e -> mettiCancelletti());
		
		KeyFrame fotogramma = new KeyFrame(Duration.seconds(0.5), evento -> scaduto());
		timer = new Timeline(fotogramma);
		timer.setCycleCount(20);
	}
	
	public void scaduto() {
		lEtichetta.setText("" + tempo);
		tempo=tempo+"#";
		
	}
	
	public void mettiCancelletti() {
		lEtichetta.setText("");
		timer.play();
		
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
