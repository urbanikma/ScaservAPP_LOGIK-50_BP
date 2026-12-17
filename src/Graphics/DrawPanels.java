package Graphics;

import App.Shared.Panel;
import App.Shared.Row;
/*
třída vykresluje půdorysně jednotlivé panely z řady
 */
public class DrawPanels {
    public static void drawPanelsFlorPlanH(V_RAM vram, Row row, int x, int y){

        for (Panel p : row.getPanelsInRow()){
            V_RAM panelVram = new V_RAM(p.getLength()/10,p.getWidth()/10);
            if (p == row.getPanelsInRow().getLast())
                x += row.getCompensation()/10;
            for (int i = 0; i < panelVram.getWidth(); i++) {
                for (int j = 0; j < panelVram.getHeight(); j++) {
                    if (i == 0 || i==(panelVram.getWidth()-1)) {
                        vram.setPixel(x+i, y+j, 255, 255, 255);
                    }else {
                        vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                    }
                }
            }


            x += p.getLength()/10;
        }
    }
    public static void drawPanelsFlorPlanV(V_RAM vram, Row row, int x, int y){

        for (Panel p : row.getPanelsInRow()){
            V_RAM panelVram = new V_RAM(p.getLength()/10,p.getWidth()/10);
            if (p == row.getPanelsInRow().getLast())
                y += row.getCompensation()/10;
            for (int i = 0; i < panelVram.getHeight(); i++) {
                for (int j = 0; j < panelVram.getWidth(); j++) {
                    if (j == 0 || j==(panelVram.getWidth()-1)) {
                        vram.setPixel(x+i, y+j, 255, 255, 255);
                    }else {
                        vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                    }
                }
            }


            y += p.getLength()/10;
        }
    }

    public static void drawPanelsView(V_RAM vram, Row row, int x, int y){
        for (Panel p : row.getPanelsInRow()){
            V_RAM panelVram = new V_RAM(p.getLength()/10,p.getHeight()/10);
            if (p == row.getPanelsInRow().getLast())
                x += row.getCompensation()/10;
            for (int i = 0; i < panelVram.getWidth(); i++) {
                for (int j = 0; j < panelVram.getHeight(); j++) {
                    if (i == 0 || i==(panelVram.getWidth()-1)||j == 0 || j==(panelVram.getHeight()-1)) {
                        vram.setPixel(x+i, y+j, 255, 255, 255);
                    }else {
                        vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                    }
                }
            }


            x += p.getLength()/10;
        }
    }
}
