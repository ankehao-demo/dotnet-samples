package calculator;

/**
 * Interface for calculator operations.
 * This is a Java port of the VB.NET IOperation interface from MEF.
 */
public interface IOperation {
    int operate(int left, int right);
    char getSymbol();
}
