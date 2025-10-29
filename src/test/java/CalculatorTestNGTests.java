import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorTestNGTests {

    private Calculator calculator;

    @BeforeMethod
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void addingTest() {
        assertEquals(calculator.add(45, 55), 100);
    }

    @Test
    public void substructionTest() {
        assertEquals(calculator.subtract(10, -60), 70);
    }

    @Test
    public void multiplicationTest() {
        assertEquals(calculator.multiply(-5, 6), -30);
    }

    @Test
    public void divisionTest() {
        assertEquals(calculator.divide(-40, 5), -8);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void divisionByZero() {
        calculator.divide(68, 0);
    }
}
