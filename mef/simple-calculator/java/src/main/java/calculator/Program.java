package calculator;

import java.util.Scanner;

/**
 * Main entry point for the MEF Simple Calculator application.
 * This is a Java port of the VB.NET Program module.
 */
public class Program {
    
    public static void main(String[] args) {
        SimpleCalculator calculator = new SimpleCalculator();
        
        // Display loaded operations
        System.out.println("Available operations: " + 
            calculator.getOperations().stream()
                .map(op -> String.valueOf(op.getSymbol()))
                .reduce((a, b) -> a + ", " + b)
                .orElse("none"));
        
        System.out.println("Enter Command:");
        
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            if (input == null || input.isEmpty()) {
                break;
            }
            System.out.println(calculator.calculate(input));
        }
        
        System.out.println("Exited");
    }
}
