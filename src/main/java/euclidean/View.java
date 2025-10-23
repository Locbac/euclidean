package euclidean;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.Observable;
import java.util.Observer;
import java.util.Random;

public class View extends Application implements Observer {
  private final Button compute = new Button("Compute");
  private final TextField inputA = new TextField("0");
  private final TextField inputB = new TextField("0");
  private final TextField output = new TextField("0");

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

    compute.setOnAction(controller);
    output.setEditable(false);

    HBox hbox = new HBox();
    hbox.getChildren().addAll(inputA, inputB, compute, output);

    // Scene
    Scene scene = new Scene(hbox);
    // Stage
    stage.setTitle("Euclidean Algorithm");
    stage.setScene(scene);
    stage.show();
  }

  @Override
  public void update(Observable o, Object arg) {
    Model m = (Model) o;
    this.output.setText(String.valueOf(m.getOutput()));
  }

  public TextField getInputA() {
    return inputA;
  }

  public TextField getInputB() {
    return inputB;
  }
}
