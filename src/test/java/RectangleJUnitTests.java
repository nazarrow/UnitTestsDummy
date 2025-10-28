import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class RectangleJUnitTests {

    @Test
    public void checkGettingLength() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        assertEquals("Rectangle get length: ", 5.7, rectangle.getLength(), 0.001);
    }

    @Test
    public void checkGettingWidth() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        assertEquals("Rectangle get width: ", 7.7, rectangle.getWidth(), 0.001);
    }

    @Test
    public void checkSettingLength() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        rectangle.setLength(8.0);
        assertEquals("Rectangle set length: ", 8.0, rectangle.getLength(), 0.001);
    }

    @Test
    public void checkSettingWidth() {
        Rectangle rectangle = new Rectangle(5.7, 7.7);
        rectangle.setWidth(5.0);
        assertEquals("Rectangle set width: ", 5.0, rectangle.getWidth(), 0.001);
    }

    @Test
    public void checkGettingArea() {
        Rectangle rectangle = new Rectangle(5.0, 7.0);
        assertEquals("Rectangle get area: ", 35.0, rectangle.getArea(), 0.001);
    }
}
