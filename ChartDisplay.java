package application;

import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChartDisplay {

    public void displayCharts(LineChart<Number, Number> functionChart, LineChart<Number, Number> derivativeChart) {
        Stage stage = new Stage();
        VBox vbox = new VBox(functionChart, derivativeChart);
        Scene scene = new Scene(vbox, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Function and Derivative Plots");
        stage.show();
    }
}
