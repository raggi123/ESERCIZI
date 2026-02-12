package it.edu.iisgubbio.testi.Frequenze;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Frequenze extends Application {
	TextField tfFrase = new TextField();
	TextField tfLettera = new TextField();
	Label lRisultato = new Label();
	
	public void start(Stage finestra) throws Exception {
		Label lFrase = new Label("frase");
		Label lLettera = new Label("lettera");
		Button bConta = new Button("conta");
		
		GridPane griglia = new GridPane();

		griglia.add(lFrase, 0, 0);
		griglia.add(lLettera, 0, 1);
		griglia.add(bConta, 0, 2);
		griglia.add(tfFrase, 1, 0);
		griglia.add(tfLettera, 1, 1);
		griglia.add(lRisultato, 1, 2);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));

		Scene scena = new Scene(griglia);

		finestra.setTitle("Elimina Spazi");
		finestra.setScene(scena);
		finestra.show();
		
		bConta.setOnAction(e -> contaLettere());
	}
	
		public void contaLettere() {
			String frase=tfFrase.getText();
			char caratteriFrase[]=frase.toCharArray();
			String lettera=tfLettera.getText();
			char carattereLettera=lettera.charAt(0);
			int contaLettere=0;
			for(int i=0 ; i<caratteriFrase.length; i++ ){
				if(caratteriFrase[i]==carattereLettera) {
					contaLettere=contaLettere+1;
				}
			}
				
			lRisultato.setText(""+contaLettere);	
		}
	
		public static void main(String[] args) {
		launch(args);
		}

}
