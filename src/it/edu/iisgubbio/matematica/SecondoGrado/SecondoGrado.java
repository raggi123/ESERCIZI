package it.edu.iisgubbio.matematica.SecondoGrado;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SecondoGrado extends Application {
	TextField tfA= new TextField();
	TextField tfB= new TextField();
	TextField tfC= new TextField();
	Label lRisultato1 = new Label();
	Label lRisultato2 = new Label();
	

	@Override
	public void start(Stage finestra) {
		Label lA = new Label("x^2+");
		Label lB = new Label("x+");
		Label lC = new Label("=0");
		Button bCalcola = new Button("calcola soluzioni");
	
		GridPane griglia = new GridPane();
		
		griglia.add(tfA, 0, 0);
		griglia.add(lA, 1, 0);
		griglia.add(tfB, 2, 0);
		griglia.add(lB,3, 0);
		griglia.add(tfC, 4, 0);
		griglia.add(lC, 5, 0);
		griglia.add(bCalcola, 0, 1,6,1);
		griglia.add(lRisultato1, 0, 2,6,1);
		griglia.add(lRisultato2, 0, 3,6,1);
		
		bCalcola.setMaxWidth(Integer.MAX_VALUE);
		lRisultato1.setMaxWidth(Integer.MAX_VALUE);
		lRisultato2.setMaxWidth(Integer.MAX_VALUE);
		
		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));
		
		bCalcola.setOnAction(e -> calcola());
		
		Scene scena = new Scene(griglia);

		finestra.setTitle("Equazioni Secondo Grado");
		finestra.setScene(scena);
		finestra.show();


		
	}
	private void calcola(){
		double a;
		double b;
		double c;
		double delta;
		double risultato1;
		double risultato2;
		String sA;
		String sB;
		String sC;
		sA = tfA.getText();
		sB = tfB.getText();
		sC = tfC.getText();
		a=Double.parseDouble(sA);
		b=Double.parseDouble(sB);
		c=Double.parseDouble(sC);
		delta=((b*b)-4*a*c);
		if (delta>0) {
			risultato1=(-(b)+Math.sqrt(delta))/2*a;
			risultato2=(-(b)-Math.sqrt(delta))/2*a;
			lRisultato1.setText(""+risultato1);
			lRisultato2.setText(""+risultato2);
		}else {
			lRisultato1.setText("è impossibile");
		}
		
		
   
		
	
	}
	
	public static void main(String[] args) {
		launch(args);
}
}
