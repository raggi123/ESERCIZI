package it.edu.iisgubbio.testi.Impiccato;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Impiccato extends Application {
	TextField tfParola=new TextField();
	Label lRisultatoParola=new Label();
	TextField tfLettera=new TextField();
	Label lRisultatoTentativi=new Label();
	String parola;
	int tentativi=0;
	public void start(Stage finestra) throws Exception {
		Button bInizia= new Button("inizia");
		Label lLettera=new Label("lettera");
		Button bProva= new Button("prova");
		
		GridPane griglia = new GridPane();

		griglia.add(tfParola, 0, 0);
		griglia.add(bInizia, 1, 0);
		griglia.add(lRisultatoParola, 0, 1);
		griglia.add(lLettera, 0, 2);
		griglia.add(tfLettera, 1, 2);
		griglia.add(bProva, 2, 2);
		griglia.add(lRisultatoTentativi, 0, 3);

		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));

		Scene scena = new Scene(griglia);

		finestra.setTitle("Elimina Spazi");
		finestra.setScene(scena);
		finestra.show();
		
		bInizia.setOnAction(e -> iniziaGioco());
		bProva.setOnAction(e -> provaLettera());
	}
	
	public void iniziaGioco() {
		parola =tfParola.getText();
		char caratteriParola[]=parola.toCharArray();
		for(int i=1 ; i<caratteriParola.length-1; i++ ){
			caratteriParola[i]='_';
		}
		String parolaDaIndovinare=new String(caratteriParola);
		lRisultatoParola.setText(parolaDaIndovinare);
		
	}
		
	public void provaLettera() {
		
		char caratteriParola[]=parola.toCharArray();
		String lettera=tfLettera.getText();
		char carattereLettera=lettera.charAt(0);
		String parolaNascosta= lRisultatoParola.getText();
		char caratteriNascosti[]=parolaNascosta.toCharArray();
	
		for(int t=0 ; t<caratteriParola.length; t++ ){
			if(carattereLettera==caratteriParola[t]) {
				caratteriNascosti[t]=carattereLettera;	
			}
		}
		String nascosti=new String(caratteriNascosti);
		lRisultatoParola.setText(nascosti);
		tentativi=tentativi+1;
		
		if(nascosti.equals(parola)) {
			lRisultatoTentativi.setText("hai vinto");
		}else {
			lRisultatoTentativi.setText("tentativi fatti="+tentativi);
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
