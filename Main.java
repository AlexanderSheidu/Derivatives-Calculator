package application;
	
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        DerivativeCalculator calculator = new DerivativeCalculator();
        Scene scene = new Scene(calculator.getView(), 800, 600);

        primaryStage.setTitle("Derivative Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
