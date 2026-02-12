package it.edu.iisgubbio.animazioni.Pingpong;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Bounds;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Pingpong extends Application{
	final int RAGGIO=20;
	Circle cerchio = new Circle(RAGGIO);
	boolean pallinaX=true;
	boolean pallinaY=true;
	final int DIMENZIONE_AREA=600;

	Rectangle rettangoloSinistra =  new Rectangle(20,60);
	Rectangle rettangoloDestra =  new Rectangle(20,60);
	Label punteggio= new Label();
	

	public void start(Stage finestra) throws Exception {
		Pane pannello = new Pane();
		pannello.getChildren().add(cerchio);
		cerchio.setCenterX(200);
		cerchio.setCenterY(500);
		cerchio.setFill(Color.RED);
		pannello.getChildren().add(punteggio);
		punteggio.setLayoutX(300);
		punteggio.setLayoutY(200);
		pannello.setMinSize(DIMENZIONE_AREA, DIMENZIONE_AREA);
		pannello.getChildren().add(rettangoloSinistra);
		pannello.getChildren().add(rettangoloDestra);
		rettangoloSinistra.setX(30);
		rettangoloSinistra.setY(300);
		rettangoloDestra.setX(540);
		rettangoloDestra.setY(300);
		Scene scena = new Scene(pannello);
		finestra.setScene(scena);
		finestra.setTitle("Avanti");
		finestra.show();
		scena.setOnKeyPressed(e->sposta(e));
		Timeline timer;
		KeyFrame fotogramma = new KeyFrame(Duration.seconds(0.007),evento -> pallina());
        timer= new Timeline(fotogramma);
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
        
        

	}
	
	public void pallina() {
		
		double x=cerchio.getCenterX();
		double y=cerchio.getCenterY();
		if (pallinaX) {
			x+=1;	
			if(x>DIMENZIONE_AREA-RAGGIO) {
				pallinaX=false;
			}
		} else{
			x-=1;
			if(x<RAGGIO ) {
				pallinaX=true;
			}
		}
		if(pallinaY) {
          y-=1;
			if(y<RAGGIO) {
				pallinaY=false;
			}
		} else{
			y+=1;
			if(y>DIMENZIONE_AREA-RAGGIO ) {
				pallinaY=true;
			}
		}
		cerchio.setCenterX(x);
		cerchio.setCenterY(y);
		
		Bounds b1 = cerchio.getBoundsInParent();
		Bounds b2 = rettangoloSinistra.getBoundsInParent();
        Bounds b3 = rettangoloDestra.getBoundsInParent();
        int squadra1=0;
        int squadra2=0;
        
        if(b1.intersects(b2)) {
            System.out.println("collisione");
            pallinaX=true;
            squadra1= squadra1+1;
            if (b1.intersects(b3)) {
            	squadra1=squadra1;
            }else {
            	squadra1=squadra1+1;
            }
        }
        
        if(b1.intersects(b3)) {
            System.out.println("collisione");
            pallinaX=false;
            squadra2= squadra2+1;
            if (b1.intersects(b2)) {
            	squadra2=squadra2;
            }else {
            	squadra2=squadra2+1;
            }
        }
        
        punteggio.setText(""+);

		
	}
	
	void sposta(KeyEvent k) {
		double y=rettangoloSinistra.getY();
		if(k.getCode()==KeyCode.UP) {
			y-=10;

			rettangoloSinistra.setY(y);
		}
		if(k.getCode()==KeyCode.DOWN) {
			y+=10;
			rettangoloSinistra.setY(y);
		}
		double x=rettangoloDestra.getY();
		if(k.getCode()==KeyCode.W) {
			x-=10;
			rettangoloDestra.setY(x);
		}
		if(k.getCode()==KeyCode.S) {
			x+=10;
			rettangoloDestra.setY(x);
		}



	}
	public static void main(String[] args) {
		launch(args);
	}
}



