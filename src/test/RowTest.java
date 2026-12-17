package test;

import App.Shared.Panel;
import App.Shared.Row;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RowTest {
    Row r;

    @BeforeEach
    void setUp(){
        r=new Row(2000,1200);
    }

    @Test
    void testCompensation(){
        assertEquals(100, r.getCompensation());

        r = new Row(4000,1500);
        assertEquals(100,r.getCompensation());
    }

    @Test
    void testRowLength() {
        int temp=r.getCompensation();

        for (Panel p : r.getPanelsInRow()){
            temp += p.getLength();
        }

        assertEquals(temp,r.getLength());
    }

    @Test
    void printForTest(){
        IO.println(r);
    }
}
