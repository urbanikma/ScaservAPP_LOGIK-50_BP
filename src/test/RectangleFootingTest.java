package test;

import App.Footing.RectangleFooting;
import org.junit.jupiter.api.Test;

public class RectangleFootingTest {
    @Test
    void testPrint() {
        RectangleFooting f = new RectangleFooting(4000, 3100, 1500);

        f.printForTest();

    }
}
