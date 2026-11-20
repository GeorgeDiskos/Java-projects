package com.iekdelta.javaclass.gui;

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
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class demo1 extends Application{
    

    @Override
    public void start(Stage stage) throws Exception {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        
        Label titleLabel = new Label("Title");
        TextField tfTitle = new TextField();
        tfTitle.setPromptText("Title");
        
        Label subLabel = new Label("Subject");
        TextField tfSubject = new TextField();
        tfSubject.setPromptText("Subject");
        
        Label description = new Label("Description");
        TextArea taDescription = new TextArea();
        taDescription.setPromptText("Give Description");
        taDescription.setPrefRowCount(5);
        
        Button cancel = new Button("Cancel");
        Button Ok = new Button("Ok");
        
        grid.add(titleLabel, 0, 0);
        grid.add(tfTitle, 1, 0);

        grid.add(subLabel, 0, 1);
        grid.add(tfSubject, 1, 1);

        grid.add(description, 0, 2);

        
        grid.add(taDescription, 0, 3, 2, 1);

      
        HBox buttonBox = new HBox(10, cancel, Ok);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 1, 4);

       
        Scene scene = new Scene(grid, 450, 350);
        stage.setTitle("Φόρμα με GridPane");
        stage.setScene(scene);
        stage.show();
        
        
       
    }

    public static void main(String[] args) {
        launch(args);
    }
} 