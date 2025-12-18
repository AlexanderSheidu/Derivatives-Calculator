package application;

public class Function {

    public double evaluate(String function, double x) {
        switch (function) {
            case "cos(x)":
                return Math.cos(x);
            case "x^3":
                return Math.pow(x, 3);
            case "4x^2":
                return 4 * Math.pow(x, 2);
            case "3^x":
                return Math.pow(3, x);
            case "|x|":
                return Math.abs(x);
            default:
                throw new IllegalArgumentException("Unknown function: " + function);
        }
    }

    public String getExpression(String function) {
        switch (function) {
            case "cos(x)":
                return "f(x) = cos(x)";
            case "x^3":
                return "f(x) = x^3";
            case "4x^2":
                return "f(x) = 4x^2";
            case "3^x":
                return "f(x) = 3^x";
            case "|x|":
                return "f(x) = |x|";
            default:
                throw new IllegalArgumentException("Unknown function: " + function);
        }
    }
}