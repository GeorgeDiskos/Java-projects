import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class Counter extends Application{
    private int count = 0;

    @Override
    public void start(Stage stage) throws Exception {
        String str = "MyVar";
        double var = 3.14;

        Label label3 = new Label(String.valueOf((int)var));

        Label label1 = new Label("Welcome!!import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class Counter extends Application{
    private int count = 0;

    @Override
    public void start(Stage stage) throws Exception {
        String str = "MyVar";
        double var = 3.14;

        Label label3 = new Label(String.valueOf((int)var));

        Label label1 = new Label("Welcome!!!");
        Label label2 = new Label(str);

        Label label = new Label(String.valueOf(count));
        //Το label εμφανιζει ΜΟΝΟ STRINGS
        //=>string: String.valueof(My_var2str)
        label.setStyle("-fx-font-size: 24px;");

        Button plus = new Button("+");
        Button minus = new Button("-");
        Button reset = new Button("Reset Counter");

        plus.setOnAction(e->label.setText(String.valueOf(++count)));
        minus.setOnAction(e->label.setText(String.valueOf(--count)));
        reset.setOnAction(e->{
            count=0;
            label.setText("0");
        });

        HBox labels = new HBox (label1);
        labels.setAlignment(Pos.BASELINE_CENTER);

        HBox minilabels = new HBox (label2,label3);
        minilabels.setAlignment(Pos.BASELINE_CENTER);

        HBox buttons = new HBox (minus,plus,reset);
        buttons.setAlignment(Pos.BOTTOM_CENTER);

        /*VBox window = new VBox (labels,minilabels,buttons,label);
        window.setAlignment(
Pos.CENTER
);*/

        VBox window1 = new VBox (labels,minilabels);
        window1.setAlignment(
Pos.CENTER
);

        VBox window = new VBox (window1,buttons,label);
        window.setAlignment(
Pos.CENTER
);

        stage.setScene(new Scene (window,1280,720));
        stage.setTitle("Counter");
        
stage.show
();
    }

    public static void main(String[] args) {
        launch(args);
    }
} !");
        Label label2 = new Label(str);

        Label label = new Label(String.valueOf(count));
        //Το label εμφανιζει ΜΟΝΟ STRINGS
        //=>string: String.valueof(My_var2str)
        label.setStyle("-fx-font-size: 24px;");

        Button plus = new Button("+");
        Button minus = new Button("-");
        Button reset = new Button("Reset Counter");

        plus.setOnAction(e->label.setText(String.valueOf(++count)));
        minus.setOnAction(e->label.setText(String.valueOf(--count)));
        reset.setOnAction(e->{
            count=0;
            label.setText("0");
        });

        HBox labels = new HBox (label1);
        labels.setAlignment(Pos.BASELINE_CENTER);

        HBox minilabels = new HBox (label2,label3);
        minilabels.setAlignment(Pos.BASELINE_CENTER);

        HBox buttons = new HBox (minus,plus,reset);
        buttons.setAlignment(Pos.BOTTOM_CENTER);

        /*VBox window = new VBox (labels,minilabels,buttons,label);
        window.setAlignment(
Pos.CENTER
);*/

        VBox window1 = new VBox (labels,minilabels);
        window1.setAlignment(
Pos.CENTER
);

        VBox window = new VBox (window1,buttons,label);
        window.setAlignment(
Pos.CENTER
);

        stage.setScene(new Scene (window,1280,720));
        stage.setTitle("Counter");
        
stage.show
();
    }

    public static void main(String[] args) {
        launch(args);
    }
} 