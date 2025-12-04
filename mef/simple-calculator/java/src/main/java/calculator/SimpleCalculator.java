package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

/**
 * Simple calculator implementation using Java ServiceLoader for plugin discovery.
 * This is a Java port of the VB.NET MySimpleCalculator class from MEF.
 */
public class SimpleCalculator implements ICalculator {
    
    private final List<IOperation> operations;
    
    public SimpleCalculator() {
        this.operations = new ArrayList<>();
        loadOperations();
    }
    
    private void loadOperations() {
        // Load operations using ServiceLoader (Java's equivalent of MEF)
        ServiceLoader<IOperation> loader = ServiceLoader.load(IOperation.class);
        for (IOperation operation : loader) {
            operations.add(operation);
        }
        
        // If no operations were loaded via ServiceLoader, add default operations
        if (operations.isEmpty()) {
            operations.add(new AddOperation());
            operations.add(new SubtractOperation());
            operations.add(new ModuloOperation());
        }
    }
    
    @Override
    public String calculate(String input) {
        if (input == null || input.isBlank()) {
            return "Could not parse command.";
        }
        
        int operatorIndex = findFirstNonDigit(input);
        if (operatorIndex < 0) {
            return "Could not parse command.";
        }
        
        char operation = input.charAt(operatorIndex);
        
        int left;
        int right;
        try {
            left = Integer.parseInt(input.substring(0, operatorIndex));
            right = Integer.parseInt(input.substring(operatorIndex + 1));
        } catch (NumberFormatException e) {
            return "Could not parse command.";
        }
        
        for (IOperation op : operations) {
            if (op.getSymbol() == operation) {
                return String.valueOf(op.operate(left, right));
            }
        }
        
        return "Operation not found!";
    }
    
    private int findFirstNonDigit(String s) {
        if (s == null || s.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return i;
            }
        }
        return -1;
    }
    
    public List<IOperation> getOperations() {
        return new ArrayList<>(operations);
    }
}
