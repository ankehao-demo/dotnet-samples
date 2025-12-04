package calculator;

/**
 * Addition operation implementation.
 * This is a Java port of the VB.NET Add class from MEF.
 */
public class AddOperation implements IOperation {
    
    @Override
    public int operate(int left, int right) {
        return left + right;
    }
    
    @Override
    public char getSymbol() {
        return '+';
    }
}
