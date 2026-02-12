package it.edu.iisgubbio.prove;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Caos extends Application {

	@Override
	public void start(Stage finestra) throws Exception {
		Button bUno= new Button(); 
		Label lCiao = new Label();
		Button bDue= new Button();
		Button bTre= new Button();
		Button bQuattro= new Button();
		Label lA = new Label();
		Label lTutti = new Label();
		Button bOtto= new Button();
		bUno.setText("uno");
		lCiao.setText("ciao");
		bDue.setText("due");
		bTre.setText("tre");
		bQuattro.setText("quattro");
		lA.setText("a");
		lTutti.setText("tutti");
		bOtto.setText("otto");
		
		GridPane griglia = new GridPane();
		Scene scena = new Scene(griglia, 300, 250);
		
		griglia.add(bUno, 0, 0);
		griglia.add(lCiao, 0, 1);
		griglia.add(bDue, 2, 2);
		griglia.add(bTre, 0, 3);
		griglia.add(bQuattro, 1, 5);
		griglia.add(lA, 0, 6);
		griglia.add(lTutti, 2, 8);
		griglia.add(bOtto, 2, 11);
		
	    finestra.setTitle("Hello World!");
	    finestra.setScene(scena);
	    finestra.show();
	    
	}
	public static void main(String[] args) {
		launch(args);
	}
}
