import org.junit.Test;

import static org.testng.Assert.assertEquals;

public class RectangleTestNGTests {

    @Test
    public void checkGettingLength() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        assertEquals(rectangle.getLength(), 5.7, 0.001, "Rectangle get length: ");
    }

    @Test
    public void checkGettingWidth() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        assertEquals(rectangle.getWidth(), 7.7, 0.001, "Rectangle get width: ");
    }

    @Test
    public void checkSettingLength() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        rectangle.setLength(8.0);
        assertEquals(rectangle.getLength(), 8.0, 0.001, "Rectangle set length: ");
    }

    @Test
    public void checkSettingWidth() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        rectangle.setWidth(5.0);
        assertEquals(rectangle.getWidth(), 5.0, 0.001, "Rectangle set width: ");
    }

    @Test
    public void checkGettingArea() {
        Rectangle rectangle = new Rectangle(5.0, 7.0);
        assertEquals(rectangle.getArea(), 35.0, 0.001, "Rectangle get area: ");
    }
}
