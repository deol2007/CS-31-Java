/**********************************************************************
* Name: Sarika D.
* Exercise 10: Tip Calculator
* Date: 11/17/2025
* Description
* This program askes the user for a amount and then calculates a 20% tip.
* This is displayed in a GUI using javafx library.
*********************************************************************/

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

import java.text.DecimalFormat;

public class TipCalculator extends Application {

	@Override
	public void start(Stage primaryStage) {
		Label promptLabel = new Label("Enter the charge:");
		TextField chargeField = new TextField();
		Button calcButton = new Button("Calculate 20% Tip");
		Label tipLabel = new Label("");

		DecimalFormat df = new DecimalFormat("0.00");
		calcButton.setOnAction(e -> {
			String text = chargeField.getText().trim();
			if (text.isEmpty()) {
				tipLabel.setText("Please enter an amount.");
				return;
			}
			try {
				double amount = Double.parseDouble(text);
				double tip = amount * 0.20;
				tipLabel.setText("Tip: $" + df.format(tip));
			} catch (NumberFormatException ex) {
				tipLabel.setText("Invalid number.");
			}
		});

		// Layout in VBox
		VBox root = new VBox(10, promptLabel, chargeField, calcButton, tipLabel);
		root.setAlignment(Pos.CENTER);
		root.setPadding(new Insets(10));

		Scene scene = new Scene(root, 320, 180);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Tip Calculator");
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}