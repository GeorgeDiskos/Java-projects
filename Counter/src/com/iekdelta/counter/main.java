package com.iekdelta.counter;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class main extends Application {

    
    private int count = 0;

    @Override
    public void start(Stage primaryStage) {
        
        Label label1 = new Label("Counter ανά 5");
        label1.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label label = new Label(String.valueOf(count));
        label.setStyle("-fx-font-size: 42px; -fx-font-weight: bold;");

        
        Button minus = new Button("-5");
        Button plus = new Button("+5");
        Button reset = new Button("Reset");

       
        plus.setOnAction(e -> {
            count += 5;
            label.setText(String.valueOf(count));
        });

        minus.setOnAction(e -> {
            count -= 5;
            label.setText(String.valueOf(count));
        });

        reset.setOnAction(e -> {
            count = 0;
            label.setText(String.valueOf(count));
        });

      
        HBox Welcome = new HBox(label1);
        Welcome.setAlignment(Pos.CENTER);
        Welcome.setPadding(new Insets(15));

        HBox Counter = new HBox(label);
        Counter.setAlignment(Pos.CENTER);

        HBox Buttons = new HBox(15, minus, plus, reset);
        Buttons.setAlignment(Pos.CENTER);
        Buttons.setPadding(new Insets(15));

        BorderPane window = new BorderPane();
        window.setTop(Welcome);
        window.setCenter(Counter);
        window.setBottom(Buttons);

    
        Scene scene = new Scene(window, 400, 250);
        primaryStage.setTitle("JavaFX Counter (-5 / +5)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
