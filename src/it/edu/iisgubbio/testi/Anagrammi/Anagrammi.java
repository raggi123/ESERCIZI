package it.edu.iisgubbio.testi.Anagrammi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Anagrammi extends Application {
	TextField tfParola1= new TextField();
	TextField tfParola2=new TextField();
	Label lRisultato=new Label();

	public void start(Stage finestra) throws Exception {
		Label lParola1=new Label("parola 1");
		Label lParola2=new Label("parola 2");
		Button bTest= new Button("test");

		GridPane griglia = new GridPane();

		griglia.add(lParola1, 0, 0);
		griglia.add(lParola2, 0, 1);
		griglia.add(bTest, 0, 2);
		griglia.add(tfParola1, 1, 0);
		griglia.add(tfParola2, 1, 1);
		griglia.add(lRisultato, 1, 2);

		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));

		Scene scena = new Scene(griglia);

		finestra.setTitle("Elimina Spazi");
		finestra.setScene(scena);
		finestra.show();

		bTest.setOnAction(e -> controllaAnagramma());
	}

	public void controllaAnagramma() {
		String parola1 =tfParola1.getText();
		String parola2 =tfParola2.getText();
		char caratteriParola1[]=parola1.toCharArray();
		char caratteriParola2[]=parola2.toCharArray();
		boolean anagramma=false;
		char appoggio1;
		char appoggio2;
		
		if (caratteriParola1.length==caratteriParola2.length) {
			int ultimoParola1=parola1.length()-1;
			int ultimoParola2=parola2.length()-1;

			for(int x=0 ; x<=ultimoParola1-1; x=x+1 ) {
				for(int y=ultimoParola1-1;y>=x;y--){
					if(caratteriParola1[y]>caratteriParola1[y+1]){
						appoggio1=caratteriParola1[y];
						caratteriParola1[y]=caratteriParola1[y+1];
						caratteriParola1[y+1]=appoggio1;
					}
				}
			}
			for(int x=0 ; x<=ultimoParola2-1; x=x+1 ) {
				for(int y=ultimoParola2-1;y>=x;y--){
					if(caratteriParola2[y]>caratteriParola2[y+1]){
						appoggio2=caratteriParola2[y];
						caratteriParola2[y]=caratteriParola2[y+1];
						caratteriParola2[y+1]=appoggio2;	
					}
				}
			}
			String parola1ordinata = new String(caratteriParola1);
			String parola2ordinata = new String(caratteriParola2);

			if (parola1ordinata.equals(parola2ordinata)) {
				anagramma=true;
			}
			if(anagramma) {
				lRisultato.setText("si sono anagrammi");
			}else {
				lRisultato.setText("no non sono anagrammi");
			}
		}else {
			lRisultato.setText("no non sono anagrammi");
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
