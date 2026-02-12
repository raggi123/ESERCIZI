package it.edu.iisgubbio.animazioni.Avanti;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Avanti extends Application{
	Timeline timer;
	Circle cerchio = new Circle(50);
	Boolean pallinax=true;
	
	public void start(Stage finestra) throws Exception {
		Pane pannello=new Pane();
		pannello.getChildren().add(cerchio);
		cerchio.setFill(Color.RED);
		cerchio.setCenterX(100);
		cerchio.setCenterY(200);
		
		Scene scena = new Scene(pannello,600,600);
		
		finestra.setScene(scena);
		finestra.setTitle("Timer");
		finestra.show();
		
		KeyFrame fotogramma = new KeyFrame(Duration.seconds(0.04), evento -> scorri());
		timer = new Timeline(fotogramma);
		timer.setCycleCount(Timeline.INDEFINITE);
		timer.play();
	}
	
	
	public void scorri() {
		double x= cerchio.getCenterX();
		
		
		if (pallinax) {
			x=x+10;
			if(x>=600) {
				pallinax=false;
			}
		}else {
			x=x-10;
			if(x<=0) {
				pallinax=true;
			}
			
		}
		cerchio.setCenterX(x);
		
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
