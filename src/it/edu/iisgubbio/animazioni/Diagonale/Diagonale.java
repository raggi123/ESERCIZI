package it.edu.iisgubbio.animazioni.Diagonale;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Diagonale extends Application{

	Circle cerchio = new Circle(100);
	boolean pallinaX=true;
	boolean pallinaY=true;

	public void start(Stage finestra) throws Exception {

		Pane pannello= new Pane();
		pannello.getChildren().add(cerchio);
		cerchio.setCenterX(200);
		cerchio.setCenterY(600);
		cerchio.setFill(Color.RED);

		Scene scena = new Scene(pannello,600,600);

		finestra.setTitle("Avanti");
		finestra.setScene(scena);
		finestra.show();
		Timeline timer;
		KeyFrame fotogramma = new KeyFrame(Duration.seconds(0.007),evento -> scadutoTimer());
        timer= new Timeline(fotogramma);
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();

    }

	public void scadutoTimer() {
		
		double x=cerchio.getCenterX();
		double y=cerchio.getCenterY();
		if (pallinaX) {
			x+=1;	
			if(x>500) {
				pallinaX=false;
			}
		} else{
			x-=1;
			if(x<100 ) {
				pallinaX=true;
			}
		}
		if(pallinaY) {
          y-=1;
			if(y<100) {
				pallinaY=false;
			}
		} else{
			y+=1;
			if(y>500 ) {
				pallinaY=true;
			}
		}
		cerchio.setCenterX(x);
		cerchio.setCenterY(y);

		

		

	}

    public static void main(String[] args) {

	    launch(args);

    }



}

