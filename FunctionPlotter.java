package application;

import javafx.scene.Node;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

public class FunctionPlotter {

    private Function function = new Function();
    private FunctionDerivative derivative = new FunctionDerivative();

    public Node[] createPlots(String selectedFunction, double x0) {
        LineChart<Number, Number> functionChart = createChart("f(x) = " + selectedFunction, "x", "y");
        LineChart<Number, Number> derivativeChart = createChart(derivative.getDerivativeExpression(selectedFunction), "x", "y");

        addSeries(functionChart, "f(x) = " + selectedFunction, (x) -> function.evaluate(selectedFunction, x), x0);
        addSeries(derivativeChart, "Derivative of " + selectedFunction, (x) -> derivative.evaluate(selectedFunction, x), x0);

        return new Node[]{functionChart, derivativeChart};
    }

    private LineChart<Number, Number> createChart(String title, String xAxisLabel, String yAxisLabel) {
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel(xAxisLabel);
        yAxis.setLabel(yAxisLabel);

        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle(title);
        return chart;
    }

    private void addSeries(LineChart<Number, Number> chart, String name, FunctionEvaluator evaluator, double x0) {
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName(name);

        for (double x = -10; x <= 10; x += 0.1) {
            series.getData().add(new XYChart.Data<>(x, evaluator.evaluate(x)));
        }

        chart.getData().add(series);
    }

    private interface FunctionEvaluator {
        double evaluate(double x);
    }
}
