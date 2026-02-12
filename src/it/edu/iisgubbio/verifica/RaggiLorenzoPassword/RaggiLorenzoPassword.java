package it.edu.iisgubbio.verifica.RaggiLorenzoPassword;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class RaggiLorenzoPassword extends Application {
	TextField tfPassword=new TextField();
	Label lRisultato=new Label();
	
	boolean primoRequisito=false;
	boolean secondoRequisito=false;
	
	
	public void start(Stage finestra) throws Exception {
		Button bLivelloSimboli=new Button("livello1");
		Button bLivelloRipetizioni=new Button("livello2");
		Button bLivelloSequenza=new Button("livello3");
		
		GridPane griglia = new GridPane();

		griglia.add(tfPassword, 0, 0);
		griglia.add(lRisultato, 0, 4);
		griglia.add(bLivelloSimboli, 0, 1);
		griglia.add(bLivelloRipetizioni, 0, 2);
		griglia.add(bLivelloSequenza, 0, 3);
		
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));

		Scene scena = new Scene(griglia);

		finestra.setTitle("Elimina Spazi");
		finestra.setScene(scena);
		finestra.show();
		
		bLivelloSimboli.setOnAction(e -> criterioSimboli());
		bLivelloRipetizioni.setOnAction(e -> criterioRipetizioni());
		bLivelloSequenza.setOnAction(e -> criterioSequenza());
		
	}
	
	public void criterioSimboli() {
		String password=tfPassword.getText();
		char caratteriPassword[] = password.toCharArray();
		
		int cont=0;
		for(int i=0 ; i<caratteriPassword.length; i++ ){
			if(caratteriPassword.length==8) {
				if(caratteriPassword[i]=='?'|| caratteriPassword[i]=='!'||caratteriPassword[i]=='-'||caratteriPassword[i]=='_'||caratteriPassword[i]=='.') {
					cont=cont+1;
				}
			}
		}	
		if(cont==1) {
			primoRequisito=true;
		}else {
			primoRequisito=false;
		}
	}
	
	public void criterioRipetizioni() {
		String password=tfPassword.getText();
		char caratteriPassword[]=password.toCharArray();
		
		int cont=0;
		for(int i=0 ; i<caratteriPassword.length; i++ ){
			for(int k=i+1 ; i<caratteriPassword.length; i++ ) {
				if(caratteriPassword[i]==caratteriPassword[k]) {
					cont=cont+1;
				} 	
		    }
		}	
		if(cont==0) {
			secondoRequisito=false;
		}
	}
	
	public void criterioSequenza() {
		if(primoRequisito && secondoRequisito) {
			
		}
	}
		
	
	
	public static void main(String[] args) {
		launch(args);
		}

}
