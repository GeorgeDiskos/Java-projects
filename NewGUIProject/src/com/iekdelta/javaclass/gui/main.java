package com.iekdelta.javaclass.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.BorderPane;

public class main extends Application{

	@Override
	public void start(Stage primarystage) {
		Label title = new Label("Welcome");
		title.setStyle("-fx-font-size: 26px; -fx-font-weight:bold;");
		HBox toptitle = new HBox(title);
		toptitle.setAlignment(Pos.TOP_CENTER);
		
		HBox vbox1 = new HBox(new Button("left"),new Button("middle"),new Button(("right")));
		TextArea textarea1 = new TextArea("title");
		//toptitle.setPadding(new Insets(0)); σαν το padding στη css
		
		StackPane stac = new StackPane(toptitle,vbox1,textarea1);
		HBox hbox = new HBox(textarea1);	
		
		BorderPane root = new BorderPane();
        root.setTop(toptitle);
        root.setCenter(textarea1);	
        root.setBottom(vbox1);
        BorderPane.setMargin(vbox1, new Insets(10));

        // Ορίζουμε το root layout μέσα στη Scene
        primarystage.setScene(new Scene(root, 800, 600));    
        primarystage.setTitle("My Borderpane");	
		
		primarystage.show();
		
	}

	public static void main(String[] args) {
		launch(args);

	}

	

}
