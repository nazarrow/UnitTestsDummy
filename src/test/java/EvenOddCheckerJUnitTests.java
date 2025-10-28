import org.junit.Test;

import static org.junit.Assert.assertFalse;

import static org.junit.Assert.assertTrue;

public class EvenOddCheckerJUnitTests {

    @Test
    public void evenNumbers() {
        assertTrue("'TRUE' is expected if the number is even", EvenOddChecker.check(6));
    }

    @Test
    public void oddNumbers() {
        assertFalse("'FALSE' is expected if the number is odd", EvenOddChecker.check(3));
    }
}
