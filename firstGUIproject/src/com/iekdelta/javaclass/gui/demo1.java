package com.iekdelta.javaclass.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class demo1 extends Application{
	
	@Override
	public void init() {
		System.out.println("hello");
	}
	
	@Override
	public void start(Stage stage) {
		System.out.println("Starting");
		stage.setScene(new Scene(new StackPane(),300,200));
		stage.setTitle("Title");
		stage.show();
	}
	
	@Override
	public void stop() {
		System.out.println("Stopping");
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
}
