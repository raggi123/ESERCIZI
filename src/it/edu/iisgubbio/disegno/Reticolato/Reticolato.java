package it.edu.iisgubbio.disegno.Reticolato;

import java.awt.Label;
import java.awt.TextField;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Reticolato extends Application{
	
	TextField tfBx = new TextField();
	TextField tfBy = new TextField();
	
	
	 public void start(Stage primaryStage) {
		 
		 Label lBx = new Label("bx");
		 Label lBy = new Label("by");
		 Button bDisegna= new Button("disegna");
		 
		 GridPane griglia = new GridPane();
		 
		 griglia.add(lBx, 0, 0);
		 griglia.add(lBy, 0, 0);
		 griglia.add(tfBx, 0, 0);
		 griglia.add(tfBy, 0, 0);
		 griglia.add(bDisegna, 0, 0);
		 
		 Scene scena = new Scene(griglia);
		 
		 
		 Canvas tela = new Canvas(300, 300);
		 GraphicsContext gc = tela.getGraphicsContext2D();
		 gc.setLineWidth(1);
		 
		 
		 

    }
	 
	 public static void main(String[] args) {
	        launch(args);
	      }
}
