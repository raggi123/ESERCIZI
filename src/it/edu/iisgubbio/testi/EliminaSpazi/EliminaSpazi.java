package it.edu.iisgubbio.testi.EliminaSpazi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class EliminaSpazi extends Application{
	
	TextField tfFrase= new TextField();
	Label lRisultatoElimina=new Label();
	Label lRisultatoSpInutili=new Label();
	Label lRisultatoTerzo=new Label();
	TextField tfTerzo= new TextField();
	
	
	public void start(Stage finestra) throws Exception {
		
		Label lFrase=new Label("frase");
		Button bES=new Button("es");
		Button bSpInutili= new Button("Sp Inutili");
		
		GridPane griglia = new GridPane();
		
		griglia.add(lFrase, 0, 0);
		griglia.add(tfFrase, 1,0);
		griglia.add(bES, 0, 1);
		griglia.add(lRisultatoElimina, 1, 1);
		griglia.add(bSpInutili, 0, 2);
		griglia.add(lRisultatoSpInutili, 1, 2);
		griglia.add(tfTerzo, 0, 3);
		griglia.add(lRisultatoTerzo, 1, 3);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Elimina Spazi");
	    finestra.setScene(scena);
	    finestra.show();
	    
	    bES.setOnAction(e -> eliminaSpazi());
	    bSpInutili.setOnAction(e -> togliSpaziInutili());
	    tfTerzo.setOnAction(e -> allargaConSpazi());
	}
	
		public void eliminaSpazi() {
			String frase=tfFrase.getText();
			String stringa="";
			char caratteri[]=frase.toCharArray();
			char spazio=' ';
			for(int i=0 ; i<caratteri.length; i++ ){
				if (caratteri[i]!=spazio) {
					stringa=stringa+caratteri[i];
				}
			}
			lRisultatoElimina.setText(stringa);
		}
		
		public void togliSpaziInutili() {
			String frase=tfFrase.getText();
			String stringa="";
			boolean cont=false;
			char caratteri[]=frase.toCharArray();
			char spazio=' ';
			for(int i=0 ; i<caratteri.length; i++ ){
				if(caratteri[i]==spazio &&cont==false) {
					stringa=stringa+caratteri[i];
					cont=true;	
				}else if(caratteri[i]!=spazio){
					stringa=stringa+caratteri[i];
					cont=false;	
				}
				lRisultatoSpInutili.setText(stringa);
			}  
			
			
		}
		public void allargaConSpazi() {
			String frase=tfFrase.getText();
			int n = Integer.parseInt(tfTerzo.getText());
			char caratteri[]=frase.toCharArray();
			char spazio=' ';
			String stringa="";
			char vettore[]=new char[n];
			for(int i=0 ; i<n; i++ ){
				
					
				
				}
			}
		
		
		public static void main(String[] args) {
			launch(args);
		}

}
