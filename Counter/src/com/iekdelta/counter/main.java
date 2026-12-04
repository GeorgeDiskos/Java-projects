package com.iekdelta.counter;

import java.io.File;
import java.util.Optional;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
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

        VBox formSection = new VBox(formGrid, actionButtons);

        // MENU
        MenuItem openFileItem = new MenuItem("Άνοιγμα αρχείου");
        openFileItem.setOnAction(e -> openFile(stage));

        MenuItem choiceItem = new MenuItem("Επιλογή θέματος");
        choiceItem.setOnAction(e -> chooseSubject());

        MenuItem exitItem = new MenuItem("Έξοδος");
        exitItem.setOnAction(e -> stage.close());

        MenuItem deleteItem = new MenuItem("Διαγραφή");
        deleteItem.setAccelerator(new KeyCodeCombination(KeyCode.DELETE));
        deleteItem.setOnAction(e -> deleteSelectedTasks());

        Menu fileMenu = new Menu("Αρχείο");
        fileMenu.getItems().addAll(openFileItem, choiceItem, new SeparatorMenuItem(), exitItem);

        Menu editMenu = new Menu("Επεξεργασία");
        editMenu.getItems().add(deleteItem);

        MenuBar bar = new MenuBar(fileMenu, editMenu);

        // Το MenuBar πάνω-πάνω και από κάτω η φόρμα
        VBox topContainer = new VBox(bar, formSection);

        BorderPane window = new BorderPane();
        window.setTop(topContainer);
        window.setCenter(listView);

        stage.setTitle("ToDo");
        stage.setScene(new Scene(window, 420, 620));
        stage.show();
    }

    private void chooseSubject() {
        ChoiceDialog<String> choice = new ChoiceDialog<>("selection1", "selection2", "selection3");
        choice.setTitle("Επιλογή");
        choice.setHeaderText("Διάλεξε μια επιλογή");
        Optional<String> userChoice = choice.showAndWait();
        userChoice.ifPresent(selected -> tfSubject.setText(selected));
    }

    private void openFile(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Επιλογή αρχείου κειμένου");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text", "*.txt"));

        File file = chooser.showOpenDialog(stage);
        if (file != null) {
            String filename = file.getName();
            tfTitle.setText(filename);
        }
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

        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Added");
        info.setContentText("New task added");
        info.showAndWait();
    }

    private void deleteSelectedTasks() {
        ObservableList<Task> selected = FXCollections.observableArrayList(
                listView.getSelectionModel().getSelectedItems()
        );
        if (selected.isEmpty()) {
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete?", ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Deletion");
        Optional<ButtonType> answer = confirm.showAndWait();

        if (answer.isPresent() && answer.get() == ButtonType.OK) {
            tasks.removeAll(selected);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}