package com.iekdelta.counter;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class main extends Application {

    public static class Task {
        private String title;
        private String subject;
        private String text;

        public Task(String title, String subject, String text) {
            this.title = title;
            this.subject = subject;
            this.text = text;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSubject() {
            return subject;
        }

        public void setSubject(String subject) {
            this.subject = subject;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        @Override
        public String toString() {
            return title + " [" + subject + "]\n" + text;
        }
    }

    private ObservableList<Task> tasks = FXCollections.observableArrayList();
    private ListView<Task> listView;

    private TextField tfTitle;
    private TextField tfSubject;
    private TextArea taText;

    @Override
    public void start(Stage stage) {
        listView = new ListView<>(tasks);
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        listView.setPlaceholder(new Label("no tasks"));

       
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(10));
        formGrid.setHgap(8);
        formGrid.setVgap(8);

        tfTitle = new TextField();
        tfTitle.setPromptText("Τίτλος");

        tfSubject = new TextField();
        tfSubject.setPromptText("Θέμα");

        taText = new TextArea();
        taText.setPromptText("Περιγραφή...");
        taText.setPrefRowCount(3);

        formGrid.add(new Label("Τίτλος:"), 0, 0);
        formGrid.add(tfTitle, 1, 0);
        formGrid.add(new Label("Θέμα:"), 0, 1);
        formGrid.add(tfSubject, 1, 1);
        formGrid.add(new Label("Περιγραφή:"), 0, 2);
        formGrid.add(taText, 0, 3, 2, 1);

        
        Button addButton = new Button("+");
        addButton.setOnAction(e -> addTask());

        Button deleteButton = new Button("-");
        deleteButton.setOnAction(e -> deleteSelectedTasks());

        HBox actionButtons = new HBox(10, addButton, deleteButton);
        actionButtons.setPadding(new Insets(0, 10, 10, 10));

        VBox topSection = new VBox(formGrid, actionButtons);

        BorderPane window = new BorderPane();
        window.setTop(topSection);
        window.setCenter(listView);

        stage.setTitle("ToDo");
        stage.setScene(new Scene(window, 400, 600));
        stage.show();
    }

    private void addTask() {
        String title = tfTitle.getText().trim();
        String subject = tfSubject.getText().trim();
        String text = taText.getText().trim();

        if (title.isEmpty() && subject.isEmpty() && text.isEmpty()) {
            return;
        }

        tasks.add(new Task(title, subject, text));
        tfTitle.clear();
        tfSubject.clear();
        taText.clear();
    }

    private void deleteSelectedTasks() {
        ObservableList<Task> selected = FXCollections.observableArrayList(
                listView.getSelectionModel().getSelectedItems()
        );
        tasks.removeAll(selected);
    }

    public static void main(String[] args) {
        launch(args);
    }
}