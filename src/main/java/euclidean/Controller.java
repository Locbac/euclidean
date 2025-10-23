package euclidean;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;

public class Controller implements EventHandler<ActionEvent> {

  private Model model;
  private View view;

  public Controller(Model model, View view) {
    this.model = model;
    this.view = view;
  }

  @Override
  public void handle(ActionEvent event) {
    if (event.getSource() instanceof Button) {
      try {
        int a = Integer.parseInt(view.getInputA().getText());
        int b = Integer.parseInt(view.getInputB().getText());
        this.model.computeAB(a, b);
      } catch (NumberFormatException e) {
        // Handle invalid input gracefully
        view.getInputA().setText("0");
        view.getInputB().setText("0");
      }
    }
  }

}
