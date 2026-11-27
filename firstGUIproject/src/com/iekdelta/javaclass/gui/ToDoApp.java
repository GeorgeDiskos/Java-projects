package com.iekdelta.javaclass.gui;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ToDoApp extends Application {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");


    public static class Task {
        private final LocalDate date;
        private final LocalTime time;
        private final String content;

        public Task(LocalDate date, LocalTime time, String content) {
            this.date = date;
            this.time = time;
            this.content = content;
        }

        public LocalDate getDate() { return date; }
        public LocalTime getTime() { return time; }
        public String getContent() { return content; }
    }

 
    private final ObservableList<Task> tasks = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
      
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("ηη/μμ/εεεε");

        TextField timeField = new TextField();
        timeField.setPromptText("ΩΩ:ΛΛ (π.χ. 14:30)");

        TextField contentField = new TextField();
        contentField.setPromptText("Τι πρέπει να κάνω;");

        Button addButton = new Button("Προσθήκη");
        addButton.setDefaultButton(true); 

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Ημερομηνία:"), datePicker);
        form.addRow(1, new Label("Ώρα:"), timeField);
        form.addRow(2, new Label("Περιεχόμενο:"), contentField);
        form.add(addButton, 1, 3);
        GridPane.setHgrow(contentField, Priority.ALWAYS);

        
        TableView<Task> table = new TableView<>(tasks);
      
        table.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        table.setPlaceholder(new Label("Δεν υπάρχουν εγγραφές"));

        TableColumn<Task, String> dateCol = new TableColumn<>("Ημερομηνία");
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDate().format(DATE_FMT)));
        dateCol.setPrefWidth(120);

        TableColumn<Task, String> timeCol = new TableColumn<>("Ώρα");
        timeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTime().format(TIME_FMT)));
        timeCol.setPrefWidth(80);

        TableColumn<Task, String> contentCol = new TableColumn<>("Περιεχόμενο");
        contentCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getContent()));
        contentCol.setPrefWidth(400);

        table.getColumns().add(dateCol);
        table.getColumns().add(timeCol);
        table.getColumns().add(contentCol);
        VBox.setVgrow(table, Priority.ALWAYS);

        Button deleteButton = new Button("Διαγραφή επιλεγμένων");
        Button clearButton = new Button("Διαγραφή όλων");
        HBox actions = new HBox(10, deleteButton, clearButton);
        actions.setAlignment(Pos.CENTER_RIGHT);

        
        addButton.setOnAction(e -> {
           
            List<String> errors = new ArrayList<>();
        
            String dateText = datePicker.getEditor().getText().trim();
            String timeText = timeField.getText().trim();
            String content = contentField.getText().trim();

            if (dateText.isEmpty()) errors.add("Η ημερομηνία είναι κενή.");
            if (timeText.isEmpty()) errors.add("Η ώρα είναι κενή.");
            if (content.isEmpty()) errors.add("Το περιεχόμενο είναι κενό.");

          
            LocalDate date = null;
            LocalTime time = null;
            if (!dateText.isEmpty()) {
                try {
                    date = datePicker.getConverter().fromString(dateText);
                } catch (DateTimeParseException ex) {
                    errors.add("Μη έγκυρη ημερομηνία.");
                }
            }
            if (!timeText.isEmpty()) {
                try {
                    time = LocalTime.parse(timeText, TIME_FMT);
                } catch (DateTimeParseException ex) {
                    errors.add("Μη έγκυρη ώρα - χρησιμοποιήστε μορφή ΩΩ:ΛΛ (π.χ. 09:05).");
                }
            }

            if (!errors.isEmpty()) {
                showAlert(AlertType.ERROR, "Σφάλμα καταχώρισης", String.join("\n", errors));
                return;
            }

            tasks.add(new Task(date, time, content));
         
            tasks.sort((a, b) -> {
                int cmp = a.getDate().compareTo(b.getDate());
                return cmp != 0 ? cmp : a.getTime().compareTo(b.getTime());
            });

            
            datePicker.setValue(null);
            datePicker.getEditor().clear();
            timeField.clear();
            contentField.clear();
            datePicker.requestFocus();
        });

        deleteButton.setOnAction(e -> {
           
            List<Task> selected = new ArrayList<>(table.getSelectionModel().getSelectedItems());
            if (selected.isEmpty()) {
                showAlert(AlertType.WARNING, "Καμία επιλογή", "Επιλέξτε μία ή περισσότερες εγγραφές για διαγραφή.");
                return;
            }
            if (confirm("Να διαγραφούν " + selected.size() + " εγγραφή/ές;")) {
                tasks.removeAll(selected);
            }
        });

        clearButton.setOnAction(e -> {
            if (tasks.isEmpty()) return;
            if (confirm("Να διαγραφούν ΟΛΕΣ οι εγγραφές (" + tasks.size() + ");")) {
                tasks.clear();
            }
        });

     
        VBox root = new VBox(15, form, table, actions);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 700, 500));
        stage.setTitle("ToDo");
        stage.show();
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean confirm(String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO);
        alert.setTitle("Επιβεβαίωση");
        alert.setHeaderText(null);
        return alert.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
