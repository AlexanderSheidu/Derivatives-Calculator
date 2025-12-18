package application;

public class FunctionDerivative {

    public double evaluate(String function, double x) {
        switch (function) {
            case "cos(x)":
                return -Math.sin(x);
            case "x^3":
                return 3 * Math.pow(x, 2);
            case "4x^2":
                return 8 * x;
            case "3^x":
                return Math.pow(3, x) * Math.log(3);
            case "|x|":
                return x == 0 ? 0 : x / Math.abs(x);
            default:
                throw new IllegalArgumentException("Unknown function: " + function);
        }
    }

    public String getDerivativeExpression(String function) {
        switch (function) {
            case "cos(x)":
                return "dy/dx = -sin(x)";
            case "x^3":
                return "dy/dx = 3x^2";
            case "4x^2":
                return "dy/dx = 8x";
            case "3^x":
                return "dy/dx = 3^x * ln(3)";
            case "|x|":
                return "dy/dx = x/|x|";
            default:
                throw new IllegalArgumentException("Unknown function: " + function);
        }
    }
}
