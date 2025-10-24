package euclidean;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Observable;
import java.util.Observer;

public class View extends Application implements Observer {
    private final Button computeGCD = new Button("Compute");
    private final TextField inputA = new TextField("0");
    private final TextField inputB = new TextField("0");
    private final TextField outputEuclidean = new TextField("0");
    private final TextField inputPrime = new TextField("0");
    private final Button isPrime = new Button("Is Prime?");
    private final TextField outputPrime = new TextField("0");

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        // Model
        Model model = new Model();
        model.addObserver(this);
        // Controller
        Controller controller = new Controller(model, this);
        // EventHandler

        computeGCD.setOnAction(controller);
        outputEuclidean.setEditable(false);
        isPrime.setOnAction(controller);
        outputPrime.setEditable(false);

        VBox vbox = new VBox();
        vbox.setPadding(new Insets(10));
        vbox.setSpacing(5);

        HBox euclidean = new HBox();
        euclidean.setPadding(new Insets(10));
        euclidean.setSpacing(5);
        euclidean.getChildren().addAll(inputA, inputB, computeGCD, outputEuclidean);

        vbox.getChildren().add(euclidean);

        HBox primes = new HBox();
        primes.setPadding(new Insets(10));
        primes.setSpacing(5);
        primes.getChildren().addAll(inputPrime, isPrime, outputPrime);

        vbox.getChildren().add(primes);

        // Scene
        Scene scene = new Scene(vbox);
        // Stage
        stage.setTitle("Euclidean Algorithm");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void update(Observable o, Object arg) {
        Model m = (Model) o;
        this.outputEuclidean.setText(String.valueOf(m.getOutputEuclidean()));
    }

    public TextField getInputA() {
        return inputA;
    }

    public TextField getInputB() {
        return inputB;
    }

    public TextField getOutputEuclidean() {
        return outputEuclidean;
    }

    public TextField getOutputPrime() {
        return outputPrime;
    }

    public TextField getInputPrime() {
        return inputPrime;
    }
}
