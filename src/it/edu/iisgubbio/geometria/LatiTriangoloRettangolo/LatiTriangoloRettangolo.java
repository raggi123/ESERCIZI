package it.edu.iisgubbio.geometria.LatiTriangoloRettangolo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LatiTriangoloRettangolo extends Application{
	TextField tfCatetominore = new TextField();
	TextField tfCatetomaggiore = new TextField();
	TextField tfIpotenusa = new TextField();
	
	public void start(Stage finestra) {
		 Label lCatetominore = new Label("catetoMinore");  
		 Label lCatetomaggiore = new Label("catetoMaggiore");  
		 Label lIpotenusa = new Label("ipotenusa");  
		
		 Button bCalcolacatetominore= new Button("calcola");
		 Button bCalcolacatetomaggiore= new Button("calcola");
		 Button bCalcolaipotenusa= new Button("calcola");
		 
		 GridPane griglia = new GridPane();
		 
		 griglia.add(lCatetominore, 0, 0);
		 griglia.add(lCatetomaggiore, 0, 1);
		 griglia.add(lIpotenusa, 0, 2);
		 griglia.add(tfCatetominore, 1, 0);
		 griglia.add(tfCatetomaggiore, 1, 1);
		 griglia.add(tfIpotenusa, 1, 2);
		 griglia.add(bCalcolacatetominore, 2, 0);
		 griglia.add(bCalcolacatetomaggiore, 2, 1);
		 griglia.add(bCalcolaipotenusa, 2, 2);
		 
		 griglia.setVgap(20);
		 griglia.setHgap(10);
		 griglia.setPadding(new Insets(30,30,30,30));
		 
		 lCatetominore.setId("cminore");
		 lCatetomaggiore.setId("cmaggiore");
		 lIpotenusa.setId("ipotenusa");
		 bCalcolaipotenusa.setId("buttonipotenusa");
		 
			
	     bCalcolacatetominore.setOnAction(e -> calcolaCatetominore());
		 bCalcolacatetomaggiore.setOnAction(e -> calcolaCatetomaggiore());
		 bCalcolaipotenusa.setOnAction(e -> calcolaIpotenusa());
			
		 
		 Scene scena = new Scene(griglia);
		 scena.getStylesheets().add("it/edu/iisgubbio/geometria/LatiTriangoloRettangolo/LatiTriangoloRettangolo.css");

		 finestra.setTitle("Hello World!");
		 finestra.setScene(scena);
		 finestra.show();
	}
	
	private void calcolaCatetominore(){
		double catetoMaggiore;
		double ipotenusa;
		double catetominore;
		String sCatetoMaggiore;
		String sIpotenusa;
		sCatetoMaggiore = tfCatetomaggiore.getText();
		sIpotenusa = tfIpotenusa.getText();
		catetoMaggiore=Double.parseDouble(sCatetoMaggiore);
		ipotenusa=Double.parseDouble(sIpotenusa);
		catetominore=Math.sqrt(ipotenusa * ipotenusa - catetoMaggiore * catetoMaggiore);
		tfCatetominore.setText(""+catetominore);
			
	 }
	private void calcolaCatetomaggiore(){
		double catetomaggiore;
		double ipotenusa;
		double catetominore;
		String sCatetominore;
		String sIpotenusa;
		sCatetominore = tfCatetominore.getText();
		sIpotenusa = tfIpotenusa.getText();
		catetominore=Double.parseDouble(sCatetominore);
		ipotenusa=Double.parseDouble(sIpotenusa);
		catetomaggiore=Math.sqrt(ipotenusa * ipotenusa - catetominore * catetominore);
		tfCatetomaggiore.setText(""+catetomaggiore);
		
	 }
	private void calcolaIpotenusa(){
		double catetomaggiore;
		double ipotenusa;
		double catetominore;
		String sCatetominore;
		String sCatetomaggiore;
		sCatetominore = tfCatetominore.getText();
		sCatetomaggiore = tfCatetomaggiore.getText();
		catetominore=Double.parseDouble(sCatetominore);
		catetomaggiore=Double.parseDouble(sCatetomaggiore);
		ipotenusa=Math.sqrt(catetomaggiore * catetomaggiore + catetominore * catetominore);
		tfIpotenusa.setText(""+ipotenusa);
		
	 }
	
	public static void main(String[] args) {
		launch(args);
	}

}
