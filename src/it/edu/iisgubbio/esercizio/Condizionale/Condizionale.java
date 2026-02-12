package it.edu.iisgubbio.esercizio.Condizionale;

//Esercizio: il fantomatico dott. Finger ha inventato la formula per calcolare il peso ideale 
//a partire dall'altezza, dal genere (maschio o femmina) e dalla corporatura: 
//prima si calcola l'altezza divisa per 60 nel caso in cui si pratica attività sportiva, 
//altrimenti l'altezza va divisa per 120. La quantità così ottenuta la chiameremo a. 
//Si riprende poi l'altezza e si toglie 100 nel caso in cui è un uomo o si toglie 112 
//nel caso in cui è una donna. Il risultato lo chiameremo b. Indicheremo ora l'indice di Finger 
//(e lo chiameremo iFinger) il risultato della somma tra le quantità a e b. 
//Il peso ideale si ottiene – in fine – dividendo l'indice di Finger per 1,1 
//se la corporatura è piccola; per 0,95 se la corporatura è grande mentre nulla si fa 
//(equivarrebbe a dividere per 1) per la normale corporatura.



import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Condizionale extends Application{
	TextField tfAltezza = new TextField();
	RadioButton rbMaschio= new RadioButton("maschio");
	RadioButton rbFemmina= new RadioButton("femmina");
	CheckBox cbSport=new CheckBox("sport");
	RadioButton rbPiccola= new RadioButton("corporatura piccola");
	RadioButton rbGrande= new RadioButton("corporatura grande");
	RadioButton rbNormale= new RadioButton("corporatura normale");
	Label lRisultato = new Label();
	

	@Override
	public void start(Stage finestra) {
		
		Label lAltezza = new Label("altezza");
		Button bCalcola=new Button("calcola");
		ToggleGroup genere=new ToggleGroup();
		rbFemmina.setToggleGroup(genere);
		rbMaschio.setToggleGroup(genere);
		ToggleGroup corporatura=new ToggleGroup();
		rbPiccola.setToggleGroup(corporatura);
		rbGrande.setToggleGroup(corporatura);
		rbNormale.setToggleGroup(corporatura);
		
		GridPane griglia = new GridPane();
		
		griglia.add(lAltezza, 0, 0);
		griglia.add(tfAltezza, 1, 0);
		griglia.add(rbMaschio, 0, 1);
		griglia.add(rbFemmina, 1, 1);
		griglia.add(cbSport,0, 2);
		griglia.add(rbPiccola,0, 3);
		griglia.add(rbGrande,1, 3);
		griglia.add(rbNormale,2, 3);
		griglia.add(bCalcola, 0, 4,3,1);
		griglia.add(lRisultato, 0, 5,3,1);
		
		griglia.setVgap(20);
		griglia.setHgap(20);
		griglia.setPadding(new Insets(30,30,30,30));
		
		bCalcola.setOnAction(e -> calcola());
		
		bCalcola.setMaxWidth(Integer.MAX_VALUE);
		lRisultato.setMaxWidth(Integer.MAX_VALUE);
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("condizionale");
		finestra.setScene(scena);
		finestra.show();
		
	}
	public void calcola() {
		String sAltezza;
		sAltezza = tfAltezza.getText();
		double altezza;
		altezza=Double.parseDouble(sAltezza);
		double a=0;
		double b=0;
		double iFinger;
		
		
		if (cbSport.isSelected()) {
			a=altezza/60;
		}else {
			a=altezza/120;
		}
		if (rbMaschio.isSelected()) {
			b=altezza-100;
		}else {
			b=altezza-112;
		}
		
		iFinger=a+b;
		if (rbPiccola.isSelected()) {
			iFinger=iFinger/1.1;
	    }else {
	    	if (rbPiccola.isSelected());
	    	    iFinger=iFinger/0.95;
	    }
		lRisultato.setText(""+iFinger);
	}
	public static void main(String[] args) {
		launch(args);
    }
}
