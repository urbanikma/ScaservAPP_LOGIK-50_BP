package test;

import App.Shared.Row;
import App.Wall.Wall;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WallTest {
    static Wall w;
    static Row r1;
    static Row r2;

    @BeforeAll
    static void setUp(){
        w = new Wall(4000,2700,200);
        r1 = new Row(4000,1200);
        r2 = new Row(4000,1500);
    }

    @Test
    void wallTest(){
        assertTrue(w.getRows().contains(r1));
        assertTrue(w.getRows().contains(r2));
    }

    @Test
    void printForTest(){
        w.printWall();
    }

}
