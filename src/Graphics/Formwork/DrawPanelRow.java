package Graphics.Formwork;

import App.Shared.Panel;
import App.Shared.Row;
import Graphics.Shared.V_RAM;

/*
třída vykresluje půdorysně jednotlivé panely z řady
 */
public class DrawPanelRow {
    public static void drawPanelsFlorPlanH(V_RAM vram, Row row, int x, int y, float scale){

        for (Panel p : row.getPanelsInRow()){
            if (p == row.getPanelsInRow().getLast())
                x += Math.round(row.getCompensation()*scale);
            drawPanelH(vram,p,x,y,scale);
            x += Math.round(p.getLength()*scale);
        }
    }

    public static void drawPanelsFlorPlanV(V_RAM vram, Row row, int x, int y, float scale){

        for (Panel p : row.getPanelsInRow()){
            if (p == row.getPanelsInRow().getLast())
                y += Math.round(row.getCompensation()*scale);
            drawPanelV(vram,p,x,y,scale);
            y += Math.round(p.getLength()*scale);
        }
    }

    public static void drawPanelH(V_RAM vram, Panel p, int x, int y, float scale){
        for (int i = 0; i < (p.getLength()*scale); i++) {
            for (int j = 0; j < (p.getWidth()*scale); j++) {
                if (i == 0 || i==(p.getLength()*scale)-1) {
                    vram.setPixel(x+i, y+j, 255, 255, 255);
                }else {
                    vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                }
            }
        }
    }

    public static void drawPanelV(V_RAM vram, Panel p, int x, int y, float scale){
        for (int i = 0; i < p.getWidth()*scale; i++) {
            for (int j = 0; j < p.getLength()*scale; j++) {
                if (j == 0 || j==(p.getLength()*scale)-1) {
                    vram.setPixel(x+i, y+j, 255, 255, 255);
                }else {
                    vram.setPixel(x + i, y + j, p.getRGB().getARGB());
                }
            }
        }
    }

    public static void drawPanelsView(V_RAM vram, Row row, int x, int y, float scale){
        for (Panel p : row.getPanelsInRow()){
            if (p == row.getPanelsInRow().getLast())
                x += Math.round(row.getCompensation()*scale);

            drawPanelView(vram,p,x,y,scale);

            x += Math.round(p.getLength()*scale);
        }
    }

    public static void drawPanelView(V_RAM vram, Panel panel, int x, int y, float scale){
        for (int i = 0; i < Math.round(panel.getLength()*scale); i++) {
            for (int j = 0; j < Math.round(panel.getHeight()*scale); j++) {
                if (i == 0 || i==(Math.round(panel.getLength()*scale)-1)||j == 0 || j==(Math.round(panel.getHeight()*scale)-1)) {
                    vram.setPixel(x+i, y+j, 255, 255, 255);
                }else {
                    vram.setPixel(x + i, y + j, panel.getRGB().getARGB());
                }
            }
        }
    }
}
