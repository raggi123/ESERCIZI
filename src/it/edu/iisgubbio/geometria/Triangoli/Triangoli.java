package it.edu.iisgubbio.geometria.Triangoli;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Triangoli extends Application {
	TextField tfLato1= new TextField();
	TextField tfLato2= new TextField();
	TextField tfLato3= new TextField();
	Label lTriangolo= new Label();
	Label lTipo= new Label();
	Label lRettangolo=new Label();

	@Override
	public void start(Stage finestra) {
		Label lLato1= new Label("lato1");
		Label lLato2= new Label("lato2");
		Label lLato3= new Label("lato3");
		Button bControlla= new Button("controlla");

		GridPane griglia = new GridPane();

		griglia.add(lLato1, 0, 0);
		griglia.add(lLato2, 0, 1);
		griglia.add(lLato3, 0, 2);
		griglia.add(tfLato1,1, 0);
		griglia.add(tfLato2, 1, 1);
		griglia.add(tfLato3, 1, 2);
		griglia.add(bControlla, 0, 3,2,1);
		griglia.add(lTriangolo, 0, 4,2,1);
		griglia.add(lTipo, 0, 5,2,1);
		griglia.add(lRettangolo, 0, 6,2,1);

		bControlla.setMaxWidth(Integer.MAX_VALUE);
		lTriangolo.setMaxWidth(Integer.MAX_VALUE);
		lTipo.setMaxWidth(Integer.MAX_VALUE);
		lRettangolo.setMaxWidth(Integer.MAX_VALUE);

		griglia.setVgap(20);
		griglia.setHgap(10);
		griglia.setPadding(new Insets(30,30,30,30));

		bControlla.setOnAction(e -> controlla());

		Scene scena = new Scene(griglia);

		finestra.setTitle("Triangoli");
		finestra.setScene(scena);
		finestra.show();



		}
	private void controlla(){
		double lato1=Double.parseDouble(tfLato1.getText());
		double lato2=Double.parseDouble(tfLato2.getText());
		double lato3=Double.parseDouble(tfLato3.getText());
		if ((lato1+lato2>lato3)&&(lato2+lato3>lato1)&&(lato1+lato3>lato2)){
			lTriangolo.setText("si, è un triangolo");	
			if (lato1==lato2 && lato2==lato3) {
				lTipo.setText("è equilatero");
			}else {
				if(lato1==lato2||lato2==lato3||lato1==lato3) {
					lTipo.setText("è isoscele");
				}else {
					lTipo.setText("è scaleno");
				}
			}
			if(lato1*lato1==lato2*lato2+lato3*lato3||lato2*lato2==lato1*lato1+lato3*lato3||lato3*lato3==lato1*lato1+lato2*lato2) {
				lRettangolo.setText("è rettangolo");
				
			}else {
				lRettangolo.setText("non è rettangolo");
			}
		}else {
			lTriangolo.setText("no, non è un triangolo");
		}
	}
	
	
		public static void main(String[] args) {
			launch(args);
	}

}
