import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorJUnitTests {

    @Test
    public void addingTest() {
        Calculator calculator = new Calculator();
        assertEquals("The sum of 'x' and 'y' should be: ", 5, calculator.add(15, -10));
    }

    @Test
    public void substructionTest() {
        Calculator calculator = new Calculator();
        assertEquals("The subtraction of 'y' from 'x' should be: ", 170, calculator.subtract(110, -60));
    }

    @Test
    public void multiplicationTest() {
        Calculator calculator = new Calculator();
        assertEquals("The multiplication of 'x' and 'y' should be: ", -30, calculator.multiply(-5, 6));
    }

    @Test
    public void divisionTest() {
        Calculator calculator = new Calculator();
        assertEquals("The division of 'x' by 'y' should be: ", -8, calculator.divide(-40, 5));
//        assertEquals("The division of 'x' by 'y' (zero) should be: ", 0, calculator.divide(67, 0));
    }
}
