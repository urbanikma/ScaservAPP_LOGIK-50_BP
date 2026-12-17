package test;

import App.Wall.Corner;
import App.Shared.Panel;
import Graphics.RGB;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CornerTest {

    static Corner c;

    @BeforeAll
    static void setUp() {
        c =new Corner(250,1500);
    }

    @Test
    void panelTest(){
        assertEquals(c.getPanel1(),new Panel(450,1500,100,new RGB(0,0,0)));
    }

    @Test
    void compensationTest(){
        assertEquals(100,c.getCompensation());
    }
}
