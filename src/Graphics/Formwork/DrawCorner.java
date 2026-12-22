package Graphics.Formwork;

import App.Wall.Wall;
import Graphics.Shared.RGB;
import Graphics.Shared.V_RAM;

public class DrawCorner {

    public static void drawCorner(V_RAM vram, Wall w, int x, int y, float scale){
        drawCornerPanels(vram,w,x,y,scale);
        drawCornerComponent(vram, w, x, y, scale);
    }

    private static void drawCornerComponent(V_RAM vram,Wall w,int x, int y, float scale){
        for(int i = 0;i<30;i++){
            for(int j = 0;j<10;j++){
                vram.setPixel(i+x,Math.round(w.getWidth()*scale+j+y),new RGB(255,255,255).getARGB());
            }
        }
        for(int i =20; i<30; i++){
            for(int j = 10; j<30; j++){
                vram.setPixel(i+x,Math.round(w.getWidth()*scale+y+j),new RGB(255,255,255).getARGB());
            }
        }
    }

    private static void drawCornerPanels(V_RAM vram,Wall w,int x, int y, float scale){
        int panelUNIX = x;
        int panelUNIY = y - Math.round(w.getCornerNext().getPanelUNI().getWidth()*scale);
        DrawPanelRow.drawPanelH(vram, w.getCornerNext().getPanelUNI(),panelUNIX, panelUNIY,scale);
        int panelX = x + Math.round((w.getCornerNext().getCornerComponentWidth()+w.getCornerNext().getWallWidth())*scale) ;
        int panelY = y;
        DrawPanelRow.drawPanelV(vram,w.getCornerNext().getPanel(),panelX,panelY,scale);
    }
}
