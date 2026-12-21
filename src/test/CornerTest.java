package test;

import App.Wall.Corner;
import App.Shared.Panel;
import Graphics.Shared.RGB;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CornerTest {

    static Corner c;

    @BeforeAll
    static void setUp() {
        c =new Corner(150,1500);
    }

    @Test
    void panelTest(){
        assertEquals(c.getPanel(),new Panel(450,1500,100,new RGB(0,0,0)));
    }

    @Test
    void uniPanelTest(){
        assertEquals(new Panel(750,1500,100,new RGB(0,0,0)),c.getPanelUNI());
    }

    @Test
    void compensationTest(){
        assertEquals(0,c.getCompensation());
    }
}
