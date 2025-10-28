import org.junit.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class EvenOddCheckerTestNGTests {
    @Test
    public void evenNumbers() {
        assertTrue(EvenOddChecker.check(600), "'TRUE' is expected if the number is even");
    }

    @Test
    public void oddNumbers() {
        assertFalse(EvenOddChecker.check(303), "'FALSE' is expected if the number is odd");
    }
}
