import org.junit.*;
import static org.junit.Assert.assertEquals;

public class CalculatorJUnitTests {

    private Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void addingTest() {
        assertEquals("The sum of 'x' and 'y' should be: ", 5, calculator.add(15, -10));
    }

    @Test
    public void substructionTest() {
        assertEquals("The subtraction of 'y' from 'x' should be: ", 170, calculator.subtract(110, -60));
    }

    @Test
    public void multiplicationTest() {
        assertEquals("The multiplication of 'x' and 'y' should be: ", -30, calculator.multiply(-5, 6));
    }

    @Test
    public void divisionTest() {
        assertEquals("The division of 'x' by 'y' should be: ", -8, calculator.divide(-40, 5));
    }

    @Test(expected = ArithmeticException.class)
    public void divisionByZero() {
        calculator.divide(45, 0);
    }
}
