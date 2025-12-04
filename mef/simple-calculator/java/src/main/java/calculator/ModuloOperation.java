package calculator;

/**
 * Modulo operation implementation (extended operation).
 * This is a Java port of the VB.NET Modulo class from MEF ExtendedOperations.
 */
public class ModuloOperation implements IOperation {
    
    @Override
    public int operate(int left, int right) {
        return left % right;
    }
    
    @Override
    public char getSymbol() {
        return '%';
    }
}
