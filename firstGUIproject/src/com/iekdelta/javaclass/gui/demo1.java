package com.iekdelta.javaclass.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class demo1 extends Application{
    
	

    @Override
    public void start(Stage stage)  {
        
    	Label l1 = new Label();
        TextField f1  = new TextField();
        TextField f2 = new TextField();
        
        
        l1.textProperty().bind(f1.textProperty());
        //l1.textProperty().unbind();  
        
        f1.text
        
        
        VBox vb = new VBox(10,l1,f1);
        stage.setScene(new Scene(vb,360,100));
        stage.setTitle("this is a title");
        
        stage.show();
        
       
    }

    public static void main(String[] args) {
        launch(args);
    }
} 