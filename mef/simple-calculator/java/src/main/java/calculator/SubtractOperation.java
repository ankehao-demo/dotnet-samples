package calculator;

/**
 * Subtraction operation implementation.
 * This is a Java port of the VB.NET Subtract class from MEF.
 */
public class SubtractOperation implements IOperation {
    
    @Override
    public int operate(int left, int right) {
        return left - right;
    }
    
    @Override
    public char getSymbol() {
        return '-';
    }
}
