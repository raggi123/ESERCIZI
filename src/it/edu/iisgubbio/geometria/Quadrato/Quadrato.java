package it.edu.iisgubbio.geometria.Quadrato;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;



public class Quadrato extends Application{
	 TextField tfLato = new TextField();
	 Label lRisultatoarea = new Label();  
	 Label lRisultatoperimetro = new Label();
	 Button bArea= new Button("area");
	 Button bPerimetro= new Button("perimetro");
	
	
	 public void start(Stage finestra) {
		 Label lLato = new Label("lato");  
		 Label lArea = new Label("area");  
		 Label lPerimetro = new Label("perimetro");  
		 
		 GridPane griglia = new GridPane();
		 
		 griglia.add(lLato, 0, 0);
		 griglia.add(tfLato, 1, 0);
		 griglia.add(bArea, 0, 1);
		 griglia.add(bPerimetro, 1, 1);
		 griglia.add(lArea, 0, 2);
		 griglia.add(lPerimetro, 0, 3);
		 griglia.add(lRisultatoarea, 1, 2);
		 griglia.add(lRisultatoperimetro, 1, 3);
		
		 bPerimetro.setOnAction(e -> calcolaPerimetro());
		 bArea.setOnAction(e -> calcolaArea());

	    Scene scena = new Scene(griglia, 300, 250);

	    finestra.setTitle("Hello World!");
	    finestra.setScene(scena);
	    finestra.show();
	  }
	 private void calcolaPerimetro(){
		 double lato;
		 double perimetro;
		 String sLato;
		 sLato = tfLato.getText();
		 lato=Double.parseDouble(sLato);
		 perimetro=(lato*4);
		 lRisultatoperimetro.setText(""+perimetro);
			
	 }
	 private void calcolaArea(){
		 double lato;
		 double area;
		 String sLato;
		 sLato = tfLato.getText();
		 lato=Double.parseDouble(sLato);
		 area=(lato*lato);
		 lRisultatoarea.setText(""+area);
			
     }
		



	  public static void main(String[] args) {
	    launch(args);
	  }
	}

