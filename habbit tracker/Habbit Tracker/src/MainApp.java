import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;

public class MainApp extends Application {
    private HabitManager manager;
    private ListView<Habit> listView;

    @Override
    public void start(Stage stage) {
        manager = new HabitManager();
        File dataFile = new File(System.getProperty("user.home"), ".habit-tracker/habits.dat");
        manager.attachStorage(new HabitStorage(dataFile));

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        Button newButton = new Button("Νέα συνήθεια");
        HBox topBar = new HBox(8, newButton);
        topBar.setPadding(new Insets(0, 0, 10, 0));
        root.setTop(topBar);

        listView = new ListView<>();
        listView.setPlaceholder(new Label("Δεν υπάρχουν ακόμα καταχωρήσεις"));
        listView.getItems().setAll(manager.getHabits());
        root.setCenter(listView);

        newButton.setOnAction(e -> openForm(null, -1));
        listView.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                int idx = listView.getSelectionModel().getSelectedIndex();
                if (idx >= 0) openDetail(idx);
            }
        });

        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("Habit Tracker");
        stage.setScene(scene);
        stage.show();
        refresh();
    }

    private void refresh() {
        listView.getItems().setAll(manager.getHabits());
    }

    private void openDetail(int index) {
        Habit h = manager.getHabits().get(index);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Προβολή συνήθειας");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        int row = 0;
        grid.add(new Label("Τίτλος:"), 0, row); grid.add(new Label(h.getTitle()), 1, row++);
        grid.add(new Label("Μέρα:"), 0, row); grid.add(new Label(h.getDayText() + " (" + h.getDayOfWeek() + ")"), 1, row++);
        grid.add(new Label("Ώρα:"), 0, row); grid.add(new Label(h.getTimeText()), 1, row++);
        grid.add(new Label("Σημειώσεις:"), 0, row);
        TextArea notes = new TextArea(h.getNotes());
        notes.setEditable(false);
        notes.setWrapText(true);
        notes.setPrefRowCount(6);
        grid.add(notes, 1, row++);

        ButtonType editBtn = new ButtonType("Επεξεργασία", ButtonBar.ButtonData.LEFT);
        ButtonType deleteBtn = new ButtonType("Διαγραφή", ButtonBar.ButtonData.LEFT);
        dialog.getDialogPane().getButtonTypes().addAll(editBtn, deleteBtn, ButtonType.CLOSE);
        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(bt -> bt);
        ButtonType res = dialog.showAndWait().orElse(ButtonType.CLOSE);
        if (res == editBtn) {
            openForm(h, index);
        } else if (res == deleteBtn) {
            boolean confirmed = confirm("Διαγραφή συνήθειας;");
            if (confirmed) {
                manager.removeHabit(index);
                refresh();
            }
        }
    }

    private boolean confirm(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle("Επιβεβαίωση");
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void openForm(Habit existing, int index) {
        Dialog<Habit> dialog = new Dialog<>();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(existing == null ? "Νέα συνήθεια" : "Επεξεργασία συνήθειας");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        TextField titleField = new TextField();
        TextField timeField = new TextField();
        TextField dayField = new TextField();
        TextArea notesArea = new TextArea();
        notesArea.setPrefRowCount(6);
        notesArea.setWrapText(true);

        int row = 0;
        grid.add(new Label("Τίτλος"), 0, row); grid.add(titleField, 1, row++);
        grid.add(new Label("Ώρα"), 0, row); grid.add(timeField, 1, row++);
        grid.add(new Label("Μέρα"), 0, row); grid.add(dayField, 1, row++);
        grid.add(new Label("Σημειώσεις"), 0, row); grid.add(notesArea, 1, row++);

        if (existing != null) {
            titleField.setText(existing.getTitle());
            timeField.setText(existing.getTimeText());
            dayField.setText(existing.getDayText());
            notesArea.setText(existing.getNotes());
        }

        ButtonType saveBtn = new ButtonType("Αποθήκευση", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveBtn, ButtonType.CANCEL);
        dialog.getDialogPane().setContent(grid);

        // validation on save
        dialog.setResultConverter(bt -> {
            if (bt != saveBtn) return null;
            try {
                String title = titleField.getText();
                String time = timeField.getText();
                String day = dayField.getText();
                String notes = notesArea.getText();
                return new Habit(title, day, time, notes);
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).showAndWait();
                return null;
            }
        });

        Habit created = dialog.showAndWait().orElse(null);
        if (created != null) {
            boolean ok;
            if (existing == null) {
                ok = manager.addHabit(created);
            } else {
                ok = manager.updateHabit(index, created);
            }
            if (!ok) {
                new Alert(Alert.AlertType.WARNING, "Υπάρχει ήδη ίδια συνήθεια (τίτλος/μέρα/ώρα)", ButtonType.OK).showAndWait();
            }
            refresh();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

