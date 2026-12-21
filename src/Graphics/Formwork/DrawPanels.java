package Graphics.Formwork;

import App.Shared.Panel;
import App.Shared.Row;
import Graphics.Shared.V_RAM;

/*
třída vykresluje půdorysně jednotlivé panely z řady
 */
public class DrawPanels {
    public static void drawPanelsFlorPlanH(V_RAM vram, Row row, int x, int y){

        for (Panel p : row.getPanelsInRow()){
            if (p == row.getPanelsInRow().getLast())
                x += row.getCompensation()/10;
            //for (int i = 0; i < (p.getLength()/10)-1; i++) {
            //    for (int j = 0; j < (p.getWidth()/10)-1; j++) {
            //        if (i == 0 || i==(p.getLength()/10)-1) {
            //            vram.setPixel(x+i, y+j, 255, 255, 255);
            //        }else {
            //            vram.setPixel(x + i, y + j, p.getRGB().getARGB());
            //        }
            //    }
            //}
            drawPanelH(vram,p,x,y);
            x += p.getLength()/10;
        }
    }

    public static void drawPanelsFlorPlanV(V_RAM vram, Row row, int x, int y){

        for (Panel p : row.getPanelsInRow()){
            if (p == row.getPanelsInRow().getLast())
                y += row.getCompensation()/10;
            //for (int i = 0; i < p.getWidth()/10; i++) {
            //    for (int j = 0; j < p.getLength()/10; j++) {
            //        if (j == 0 || j==(p.getLength()/10)-1) {
            //            vram.setPixel(x+i, y+j, 255, 255, 255);
            //        }else {
            //            vram.setPixel(x + i, y + j, p.getRGB().getARGB());
            //        }
            //    }
            //}
            drawPanelV(vram,p,x,y);
            y += p.getLength()/10;
        }
    }

    public static void drawPanelH(V_RAM vram, Panel p, int x, int y){
        for (int i = 0; i < (p.getLength()/10); i++) {
            for (int j = 0; j < (p.getWidth()/10); j++) {
                if (i == 0 || i==(p.getLength()/10)-1) {
                    vram.setPixel(x+i, y+j, 255, 255, 255);
                }else {
                    vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                }
            }
        }
    }

    public static void drawPanelV(V_RAM vram, Panel p, int x, int y){
        for (int i = 0; i < p.getWidth()/10; i++) {
            for (int j = 0; j < p.getLength()/10; j++) {
                if (j == 0 || j==(p.getLength()/10)-1) {
                    vram.setPixel(x+i, y+j, 255, 255, 255);
                }else {
                    vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                }
            }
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
