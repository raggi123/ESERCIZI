package it.edu.iisgubbio.funzione.Fibonacci;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Fibonacci extends Application {
	
	TextField tfNumero = new TextField();
	Label lRisultato= new Label();
	
	public void start(Stage finestra) throws Exception {
		
		Label lNumero=new Label("numero");
		Button bFib=new Button("fib");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lNumero, 0, 0);
		griglia.add(tfNumero, 1,0);
		griglia.add(bFib, 0, 1);
		griglia.add(lRisultato, 1, 1);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Fibonacci");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bFib.setOnAction(e -> calcolaFibonacci());
	}
	
	int fib(int x) {
		int fibonacci=0;
		
		if (x==0) {
			fibonacci=0;
		}
		if (x==1) {
			fibonacci=1;
		}
	    if (x!=0 && x!=1) {
	    	fibonacci=fib(x-1)+fib(x-2);
	    }
	    return fibonacci;
	}
	
	public void calcolaFibonacci() {
		int x = Integer.parseInt(tfNumero.getText());
		int fibonacci = fib(x);
		lRisultato.setText(""+fibonacci);	
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
