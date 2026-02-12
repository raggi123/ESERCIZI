package it.edu.iisgubbio.disegno.Cerchi;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Cerchi extends Application {

  @Override
  public void start(Stage primaryStage) {
    // creiamo un pannello specificando larghezza e altezza
    Canvas tela = new Canvas(300, 400);
    // otteniamo l'oggetto che ci permette di disegnare
    GraphicsContext gc = tela.getGraphicsContext2D();
    gc.setFill(Color.RED);
    gc.setLineWidth(1);
    gc.setFill(Color.BLUE);
    gc.setLineWidth(1);
    gc.fillOval(50, 70, 200, 200);
    gc.setFill(Color.GREEN);
    gc.setLineWidth(1);
    gc.fillOval(100, 100, 20, 20);
    gc.setFill(Color.BLACK);
    gc.setLineWidth(1);
    gc.fillOval(180, 100, 20, 20);

    GridPane pannello = new GridPane();
    // inseriamo il nostro canvas nella finestra
    pannello.add(tela, 0, 0);

    Scene scene = new Scene(pannello);
    primaryStage.setTitle("Hello Canvas!");
    primaryStage.setScene(scene);
    primaryStage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
