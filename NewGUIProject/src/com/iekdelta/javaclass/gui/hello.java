package com.iekdelta.javaclass.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class hello extends Application{
	
	
	
	@Override
	public void start(Stage primarystage) {
		Label titleLabel = new Label("Title");
		titleLabel.setStyle("-fx-text-fill: #FF5656; -fx-background-color: #000000");
		HBox titleBox = new HBox(titleLabel);
		titleBox.setAlignment(Pos.TOP_LEFT);
		titleBox.setPadding(new Insets(30));
		
		HBox buttonsBox1 = new HBox(10,new Button("Plus"),new Button("Minus"));
		buttonsBox1.setAlignment(Pos.BOTTOM_CENTER);
	}
	
	public static void main	(String[] args) {
		
	}

	
	
}
