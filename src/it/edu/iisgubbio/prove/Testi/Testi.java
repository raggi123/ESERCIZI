package it.edu.iisgubbio.prove.Testi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Testi extends Application {
	
	TextField tfNome = new TextField();
	Button bSaluta = new Button("saluta");
	Label lRisultato = new Label();
@Override
public void start(Stage finestra) throws Exception {
	Label lNome = new Label("nome");
	Label lNazione = new Label("nazione");
	Label lColore = new Label("colore");
	TextField tfNazione = new TextField();
	TextField tfColore = new TextField();
	Button bTutto = new Button("tutto");
	
	
	
	GridPane griglia = new GridPane();
	
	griglia.add(lNome, 0, 0);
	griglia.add(lNazione, 1, 0);
	griglia.add(lColore, 2, 0);
	griglia.add(tfNome, 0, 1);
	griglia.add(tfNazione, 1,1);
	griglia.add(tfColore, 2,1);
	griglia.add(bTutto, 0, 2, 2, 1);
	griglia.add(bSaluta, 2,2);
	griglia.add(lRisultato, 0, 3, 3, 1);
	
	bSaluta.setOnAction(e -> esegui());

	
	bTutto.setMaxWidth(Integer.MAX_VALUE);
	lRisultato.setMaxWidth(Integer.MAX_VALUE);
	griglia.setVgap(20);
	griglia.setHgap(10);
	griglia.setPadding(new Insets(30,30,30,30));
	
	Scene scena = new Scene(griglia);
	
	finestra.setTitle("Hello World!");
    finestra.setScene(scena);
    finestra.show();
}
public void esegui() {
	   String utente;
	   utente = tfNome.getText();
	   lRisultato.setText("Signor " + utente + " Le auguro buona giornata!");
	}
public static void main(String[] args) {
	launch(args);
}


}


