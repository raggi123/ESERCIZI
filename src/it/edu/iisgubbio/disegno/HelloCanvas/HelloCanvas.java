//package it.edu.iisgubbio.disegno;
package it.edu.iisgubbio.disegno.HelloCanvas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class HelloCanvas extends Application{

    @Override
    public void start(Stage primaryStage) {
        // creiamo un pannello specificando larghezza e altezza
        Canvas tela = new Canvas(300, 260);
        // otteniamo l'oggetto che ci permette di disegnare
        GraphicsContext gc = tela.getGraphicsContext2D();
        gc.setFill(Color.YELLOW);
        gc.setLineWidth(1);
        gc.fillOval(50, 50, 200, 200);
        gc.setFill(Color.BLACK);
        gc.fillOval(100, 100, 20, 20);
        gc.fillOval(180, 100, 20, 20);
        gc.setStroke(Color.RED);
        gc.setLineWidth(8);
        gc.strokeLine(100, 200, 150, 220);
        gc.strokeLine(150, 220, 200, 200);

        GridPane pannello = new GridPane();
        // inseriamo il nostro canvas nella finestra
        pannello.add(tela, 0, 0);
        
        // aggiungiamo il button
        Button bTriste = new Button("triste");
        pannello.add(bTriste, 0, 1);
        
        // aggiungiamo il button
        Button bOcchio = new Button("occhio");
        pannello.add(bOcchio, 0, 2);
        
        // aggiungiamo l'azione al bottone
        bTriste.setOnAction(e -> {
            gc.clearRect(0, 0, tela.getWidth(), tela.getHeight());
            gc.setFill(Color.YELLOW);
            gc.setLineWidth(1);
            gc.fillOval(50, 50, 200, 200);
            gc.setFill(Color.BLACK);
            gc.fillOval(100, 100, 20, 20);
            gc.fillOval(180, 100, 20, 20);
            gc.setStroke(Color.RED);
            gc.setLineWidth(8);
            gc.strokeLine(100, 200, 150, 220);
            gc.strokeLine(150, 220, 200, 200);
        });
        
        // aggiungiamo l'azione al bottone
        bOcchio.setOnAction(e -> {
            gc.clearRect(0, 0, tela.getWidth(), tela.getHeight());
            gc.setFill(Color.YELLOW);
            gc.setLineWidth(1);
            gc.fillOval(50, 50, 200, 200);
            gc.setFill(Color.BLACK);
            gc.fillOval(100, 100, 20, 20);
            gc.fillOval(180, 100, 50, 50);
            gc.setStroke(Color.RED);
            gc.setLineWidth(8);
            gc.strokeLine(100, 220, 150, 200);
            gc.strokeLine(150, 200, 200, 220);
        });

        Scene scene = new Scene(pannello);
        primaryStage.setTitle("Hello Canvas!");
        primaryStage.setScene(scene);
        primaryStage.show();
      }

      public static void main(String[] args) {
        launch(args);
      }
}