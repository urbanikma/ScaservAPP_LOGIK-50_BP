package test;

import App.Shared.Panel;
import App.Shared.PanelManager;
import Graphics.Shared.RGB;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PanelManagerTest {

    static Panel testPanel1;
    static Panel testPanel2;
    static Panel testPanel3;

    @BeforeAll
    static void setUp(){
        testPanel1 = new Panel(900,1200,100,new RGB(0,0,0));
        testPanel2 = new Panel(300,1500,100,new RGB(0,0,0));
        testPanel3 = new Panel(testPanel1);
    }

    @Test
    void testEquals(){
        assertNotEquals(testPanel2,testPanel1);
        assertEquals(testPanel1,testPanel3);
    }

    @Test
    void testGetLargest() {
        assertEquals(testPanel1.getLength(), PanelManager.getLargestPanel(testPanel1.getHeight()).getLength());
        assertEquals(testPanel1.getHeight(), PanelManager.getLargestPanel(testPanel1.getHeight()).getHeight());
    }

    @Test
    void testGetClosestSmaller() {
        assertEquals(testPanel2.getLength(), PanelManager.getClosestSmallerPanel(testPanel2.getLength(),testPanel2.getHeight()).getLength());
        assertEquals(testPanel2.getHeight(), PanelManager.getClosestSmallerPanel(testPanel2.getLength(),testPanel2.getHeight()).getHeight());
    }
}
