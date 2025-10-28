import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorTestNGTests {

    @Test
    public void addingTest() {
        Calculator calculator = new Calculator();
        assertEquals(calculator.add(45, 55), 100);
    }

    @Test
    public void substructionTest() {
        Calculator calculator = new Calculator();
        assertEquals(calculator.subtract(10, -60), 70);
    }

    @Test
    public void multiplicationTest() {
        Calculator calculator = new Calculator();
        assertEquals(calculator.multiply(-5, 6), -30);
    }

    @Test
    public void divisionTest() {
        Calculator calculator = new Calculator();
        assertEquals(calculator.divide(-40, 5), -8);
//        assertEquals("The division of 'x' by 'y' (zero) should be: ", 0, calculator.divide(67, 0));
    }
}
