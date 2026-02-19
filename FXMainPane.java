import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2: declare five buttons, a label, and a textfield
	//                 declare two HBoxes
	Button helloButton, howdyButton, chineseButton, clearButton, exitButton;
	Label feedbackLabel;
	TextField textField;
	HBox hBox1, hBox2;

	//student Task #4: declare an instance of DataManager
	DataManager dataManager;

	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2: instantiate the buttons, label, textfield, and HBoxes
		helloButton = new Button("Hello");
		howdyButton = new Button("Howdy");
		chineseButton = new Button("Chinese");
		clearButton = new Button("Clear");
		exitButton = new Button("Exit");
		feedbackLabel = new Label("Feedback:");
		textField = new TextField();
		hBox1 = new HBox();
		hBox2 = new HBox();

		//student Task #4: instantiate the DataManager instance
		dataManager = new DataManager();

		//student Task #4: set margins and set alignment of the components
		Insets insets = new Insets(10);
		HBox.setMargin(helloButton, insets);
		HBox.setMargin(howdyButton, insets);
		HBox.setMargin(chineseButton, insets);
		HBox.setMargin(clearButton, insets);
		HBox.setMargin(exitButton, insets);
		HBox.setMargin(feedbackLabel, insets);
		HBox.setMargin(textField, insets);
		hBox1.setAlignment(Pos.CENTER);
		hBox2.setAlignment(Pos.CENTER);

		//student Task #4: set buttons to respond to clicks
		helloButton.setOnAction(new ButtonHandler());
		howdyButton.setOnAction(new ButtonHandler());
		chineseButton.setOnAction(new ButtonHandler());
		clearButton.setOnAction(new ButtonHandler());
		exitButton.setOnAction(new ButtonHandler());

		//student Task #3: add the label and textfield to one of the HBoxes
		//                  add the buttons to the other HBox
		//                  add the HBoxes to this FXMainPane (a VBox)
		hBox1.getChildren().addAll(helloButton, howdyButton, chineseButton, clearButton, exitButton);
		hBox2.getChildren().addAll(feedbackLabel, textField);
		getChildren().addAll(hBox1, hBox2);
	}

	//Task #4: create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent event) {
			if (event.getTarget() == helloButton) {
				textField.setText(dataManager.getHello());
			} else if (event.getTarget() == howdyButton) {
				textField.setText(dataManager.getHowdy());
			} else if (event.getTarget() == chineseButton) {
				textField.setText(dataManager.getChinese());
			} else if (event.getTarget() == clearButton) {
				textField.setText("");
			} else if (event.getTarget() == exitButton) {
				Platform.exit();
				System.exit(0);
			}
		}
	}
}
