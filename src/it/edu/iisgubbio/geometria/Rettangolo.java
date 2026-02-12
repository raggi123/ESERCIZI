package it.edu.iisgubbio.geometria;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Rettangolo extends Application {
	Button bArea= new Button();
	Button bPerimetro= new Button();
	TextField tfAltezza = new TextField();
	TextField tfBase = new TextField();
	Label lRisultato = new Label();
	@Override
	public void start(Stage finestra) throws Exception {
		Label lBase = new Label();
		Label lAltezza = new Label();
		lBase.setText("base");
		lAltezza.setText("altezza");
		bArea.setText("area");
		bPerimetro.setText("perimetro");
		GridPane griglia = new GridPane();
		
		griglia.add(lBase, 0, 0);
		griglia.add(tfBase, 1, 0);
		griglia.add(lAltezza, 0, 1);
		griglia.add(tfAltezza, 1, 1);
		griglia.add(bArea, 2, 0, 1, 2);
		griglia.add(bPerimetro, 0, 2, 3,1);
		griglia.add(lRisultato, 0, 3, 3, 1);
		
		bPerimetro.setMaxWidth(Integer.MAX_VALUE);
		bArea.setMaxHeight(Integer.MAX_VALUE);
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		bPerimetro.setOnAction(e -> calcolaPerimetro());
		bArea.setOnAction(e -> calcolaArea());
		
		Scene scena = new Scene(griglia);
		
		finestra.setTitle("Hello World!");
	    finestra.setScene(scena);
	    finestra.show();
	}
	private void calcolaPerimetro(){
		double base;
		double altezza;
		double perimetro;
		String sBase;
		String sAltezza;
		sBase=tfBase.getText();
		sAltezza=tfAltezza.getText();
		base=Double.parseDouble(sBase);
		altezza=Double.parseDouble(sAltezza);
		perimetro=(base+altezza)*2;
		lRisultato.setText(""+perimetro);
     }
	private void calcolaArea(){
		double base;
		double altezza;
		double area;
		String sBase;
		String sAltezza;
		sBase=tfBase.getText();
		sAltezza=tfAltezza.getText();
		base=Double.parseDouble(sBase);
		altezza=Double.parseDouble(sAltezza);
		area=(base*altezza);
		lRisultato.setText(""+area);
     }
	
	public static void main(String[] args) {
		launch(args);
	}
}

