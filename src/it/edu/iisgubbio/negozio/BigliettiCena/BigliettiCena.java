package it.edu.iisgubbio.negozio.BigliettiCena;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
public class BigliettiCena extends Application{
	ComboBox<String> cMenù = new ComboBox<>();
	ComboBox<String> cGiorno = new ComboBox<>();
	TextField tfNpersone= new TextField();
	Label lRisultato= new Label();
	
	

	public void start(Stage finestra) {
		
		cMenù.getItems().add("3 portate");
	    cMenù.getItems().add("4 portate");
	    cMenù.getItems().add("5 portate");
	    cMenù.getItems().add("8 portate");
	    
	    cGiorno.getItems().add("lun");
	    cGiorno.getItems().add("mar");
	    cGiorno.getItems().add("mer");
	    cGiorno.getItems().add("gio");
	    cGiorno.getItems().add("ven");
	    cGiorno.getItems().add("sab");
	    cGiorno.getItems().add("dom");
	    
		GridPane griglia = new GridPane();
		
		Label lMenù =new Label("menù");
		Label lGiorno =new Label("giorno");
		Label lNpersone = new Label("n persone");
		Button bTotale= new Button("totale");
		
		griglia.add(lMenù, 0, 0);
		griglia.add(lGiorno, 0, 1);
		griglia.add(lNpersone, 0, 2);
		griglia.add(cMenù, 1, 0);
		griglia.add(cGiorno, 1, 1);
		griglia.add(tfNpersone, 1, 2);
		griglia.add(bTotale, 0, 3, 2,1);
		griglia.add(lRisultato, 0, 4);
		
		bTotale.setMaxWidth(Integer.MAX_VALUE);
		
		griglia.setVgap(20);
		griglia.setHgap(20);
		griglia.setPadding(new Insets(30,30,30,30));
		
		bTotale.setOnAction(e -> calcolaTotale());
		
        Scene scena = new Scene(griglia);
		
		finestra.setTitle("BigliettiCena");
		finestra.setScene(scena);
		finestra.show();
		}
	
	private void calcolaTotale(){
		String sMenù = cMenù.getValue();
		String sGiorno = cGiorno.getValue();
		int persone=Integer.parseInt(tfNpersone.getText());
		int costoPersona;
		int totale;
		
		switch (sMenù){
		case "3 Portate":
			costoPersona=25;
			break;
		case "4 Portate":
		    costoPersona=30;
		    break;
		case "5 Portate":
		    costoPersona=35;
		    break;
		default:
		    costoPersona=50;
		
		}
		switch (sGiorno) {
		case "lun":
		case "mar":
		case "mer":
		case "gio":
			costoPersona= costoPersona+0;
			break;
		case "ven":
		case "sab":
			costoPersona=costoPersona+15;
			break;
		default:
			costoPersona=costoPersona+10;
		}
		
		totale=costoPersona*persone;
		lRisultato.setText(""+totale);
		
		
	}
	public static void main(String[] args) {
		launch(args);
    }
}
