package it.edu.iisgubbio.animazioni;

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

public class Animazioni extends Application {
	Label lEtichetta = new Label("10");
	Button bVia = new Button("Via");
	int numero = 10;
	Timeline timer;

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
		bVia.setOnAction(e -> avviaIlTimer());
		KeyFrame fotogramma = new KeyFrame(Duration.seconds(0.5), evento -> scadutoTimer());
		timer = new Timeline(fotogramma);
		timer.setCycleCount(10);

	}

	public void scadutoTimer() {
		numero--;
		lEtichetta.setText("" + numero);
	}

	public void avviaIlTimer() {
		lEtichetta.setText("10");
		timer.play();
	}

	public static void main(String[] args) {
		launch(args);
	}
}