package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for the Simple Calculator.
 */
class SimpleCalculatorTest {
    
    private SimpleCalculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new SimpleCalculator();
    }
    
    @Test
    void testAddition() {
        assertEquals("5", calculator.calculate("2+3"));
        assertEquals("100", calculator.calculate("50+50"));
        assertEquals("0", calculator.calculate("0+0"));
    }
    
    @Test
    void testSubtraction() {
        assertEquals("2", calculator.calculate("5-3"));
        assertEquals("-5", calculator.calculate("0-5"));
        assertEquals("0", calculator.calculate("10-10"));
    }
    
    @Test
    void testModulo() {
        assertEquals("1", calculator.calculate("5%2"));
        assertEquals("0", calculator.calculate("10%5"));
        assertEquals("3", calculator.calculate("13%5"));
    }
    
    @Test
    void testInvalidInput() {
        assertEquals("Could not parse command.", calculator.calculate(""));
        assertEquals("Could not parse command.", calculator.calculate("abc"));
        assertEquals("Could not parse command.", calculator.calculate("123"));
    }
    
    @Test
    void testUnknownOperation() {
        assertEquals("Operation not found!", calculator.calculate("5*3"));
        assertEquals("Operation not found!", calculator.calculate("10/2"));
    }
    
    @Test
    void testOperationsLoaded() {
        assertFalse(calculator.getOperations().isEmpty());
        assertTrue(calculator.getOperations().size() >= 3);
    }
    
    @Test
    void testNullInput() {
        assertEquals("Could not parse command.", calculator.calculate(null));
    }
    
    @Test
    void testWhitespaceInput() {
        assertEquals("Could not parse command.", calculator.calculate("   "));
    }
}
