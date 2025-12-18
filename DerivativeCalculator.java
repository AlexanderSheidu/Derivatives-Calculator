package application;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.text.DecimalFormat;

public class DerivativeCalculator {
    private BorderPane root;
    private TextField inputField;
    private Button calculateButton;
    private ListView<String> functionList;
    private VBox chartBox;
    private TextArea resultArea;

    private static final DecimalFormat df = new DecimalFormat("#.##");

    public DerivativeCalculator() {
        root = new BorderPane();
        inputField = new TextField();
        calculateButton = new Button("Calculate Derivative");
        functionList = new ListView<>();
        chartBox = new VBox();
        resultArea = new TextArea();

        ObservableList<String> shapes = FXCollections.observableArrayList(
                "f(x) = cos(x)", 
                "f(x) = x^3", 
                "f(x) = 4x^2", 
                "f(x) = 3^x", 
                "f(x) = |x|"
        );
        functionList.setItems(shapes);
        functionList.setPrefWidth(200);
        functionList.setPrefHeight(100);
        functionList.setOrientation(Orientation.HORIZONTAL);

        HBox topPanel = new HBox(10, functionList, inputField, calculateButton);
        topPanel.setPadding(new Insets(10));

        // Set preferred size for the resultArea
        resultArea.setPrefHeight(55);
        resultArea.setMaxHeight(55);
        resultArea.setPrefWidth(675);
        resultArea.setMaxWidth(675);
        resultArea.setEditable(false);

        StackPane resultPane = new StackPane(resultArea);
        resultPane.setPadding(new Insets(10, 10, 30, 10));

        root.setTop(topPanel);
        root.setCenter(chartBox);
        root.setBottom(resultPane);

        calculateButton.setOnAction(e -> plotFunctions());
    }

    private void plotFunctions() {
    	String selectedFunction = functionList.getSelectionModel().getSelectedItem();
        if (selectedFunction == null) {
            displayInputError("No function selected. Please select a function from the list.");
            return;
        }
    	
        String inputText = inputField.getText();
        if (inputText.isEmpty()) {
            displayInputError("No number entered. Please enter a number between -50 and 50.");
            return;
        }

        double theinput;
        try {
            theinput = Double.parseDouble(inputText);
            if (theinput < -50 || theinput > 50) {
                displayInputError("The number must be between -50 and 50.");
                return;
            }
            // Round x0 to 2 decimal places
            theinput = Math.round(theinput * 100.0) / 100.0;
        } catch (NumberFormatException ex) {
            displayInputError("Invalid input. Please enter a valid number.");
            return;
        }

        String functionName = selectedFunction.replace("f(x) = ", "");
        FunctionPlotter plotter = new FunctionPlotter();
        chartBox.getChildren().clear();
        chartBox.getChildren().addAll(plotter.createPlots(functionName, theinput));

        FunctionDerivative derivative = new FunctionDerivative();
        String resultText;
        if (functionName.equals("|x|") && theinput == 0) {
            resultText = "At x = " + df.format(theinput) + ", the derivative of |x| is undefined.";
        } else {
            double derivativeValue = derivative.evaluate(functionName, theinput);
            // Format derivative value to handle -0 as 0
            String formattedValue = df.format(derivativeValue);
            if (formattedValue.equals("-0")) {
                formattedValue = "0";
            }
            resultText = "At x = " + df.format(theinput) + ", the derivative " + derivative.getDerivativeExpression(functionName) + " is " + formattedValue;
        }
        resultArea.setText(resultText);
    }

    private void displayInputError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public BorderPane getView() {
        return root;
    }
}


