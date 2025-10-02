import java.util.Scanner;

public class BasicCalculator {
    // Addition
    public double add(double x, double y) {
        return x + y;
    }

    // Subtraction
    public double subtract(double x, double y) {
        return x - y;
    }

    // Multiplication
    public double multiply(double x, double y) {
        return x * y;
    }

    // Division with error handling
    public String divide(double x, double y) {
        if (y == 0) {
            return "Error: Division by zero.";
        }
        return Double.toString(x / y);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BasicCalculator calculator = new BasicCalculator();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.print("Enter operation (+, -, *, /): ");
        String operation = scanner.next();

        String result;
        switch (operation) {
            case "+":
                result = Double.toString(calculator.add(num1, num2));
                break;
            case "-":
                result = Double.toString(calculator.subtract(num1, num2));
                break;
            case "*":
                result = Double.toString(calculator.multiply(num1, num2));
                break;
            case "/":
                result = calculator.divide(num1, num2);
                break;
            default:
                result = "Invalid operation.";
        }

        System.out.println("Result: " + result);
    }
}
