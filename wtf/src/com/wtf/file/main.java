package com.wtf.file;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class main extends Application {

    @Override
    public void start(Stage primaryStage) {
        
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        
        Label lblTitle = new Label("Τίτλος:");
        TextField tfTitle = new TextField();
        tfTitle.setPromptText("Τιτλος");

        Label lblSubject = new Label("Θέμα:");
        TextField tfSubject = new TextField();
        tfSubject.setPromptText("Θέμα");

        Label lblDescription = new Label("Περιγραφή:");
        TextArea taDescription = new TextArea();
        taDescription.setPromptText("Γράψε εδώ την περιγραφή...");
        taDescription.setPrefRowCount(5);

        Button btnCancel = new Button("Ακύρωση");
        Button btnOk = new Button("OK!");

      
        btnOk.setOnAction(e -> {
            System.out.println("Τίτλος: " + tfTitle.getText());
            System.out.println("Θέμα: " + tfSubject.getText());
            System.out.println("Περιγραφή: " + taDescription.getText());
        });

        btnCancel.setOnAction(e -> {
            tfTitle.clear();
            tfSubject.clear();
            taDescription.clear();
        });

     
        grid.add(lblTitle, 0, 0);
        grid.add(tfTitle, 1, 0);

        grid.add(lblSubject, 0, 1);
        grid.add(tfSubject, 1, 1);

        grid.add(lblDescription, 0, 2);

      
        grid.add(taDescription, 0, 3, 2, 1);

      
        HBox buttonBox = new HBox(10, btnCancel, btnOk);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 1, 4);

       
        Scene scene = new Scene(grid, 450, 350);
        primaryStage.setTitle("Φόρμα με GridPane");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
