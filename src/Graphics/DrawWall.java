package Graphics;

import App.Shared.Panel;
import App.Shared.Row;
import App.Wall.Wall;

public class DrawWall {
    private  V_RAM vram;
    private float scale = 0.1F;
    private int margin = 50;

    public DrawWall(int length,int height, int width ){
        Wall w = new Wall(length, height, width);
        setVram(drawWallDocumentation(w));
    }

    private V_RAM drawWallDocumentation(Wall w){
        V_RAM vram = new V_RAM(calculateVRAMWidth(w),calculateVRAMHeight(w));

        drawWallH(vram, w);

        return vram;
    }

    private void drawWallH(V_RAM vram, Wall w){

        DrawPanels.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),margin,calculateMarginFlorPlan(w.getRows().getFirst().getPanelsInRow().getFirst()));
        DrawPanels.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),margin,calculateDistanceFlorPlan(w.getWidth()));

        int tempMarginForView = 0;

        for (Row r : w.getRows()) {
            DrawPanels.drawPanelsView(vram, r, margin, calculateMarginForView(w)+tempMarginForView);
            tempMarginForView = Math.round(r.getHeight()*scale);
        }
    }

    private int calculateMarginFlorPlan(Panel panel){
        return Math.round(margin-(panel.getWidth()*scale));
    }

    private int calculateDistanceFlorPlan(int distance){
        return Math.round(margin+distance*scale);
    }

    private int calculateMarginForView(Wall w){
        return Math.round((w.getWidth()*scale)+2*margin);
    }

    private int calculateVRAMWidth(Wall w){
        return Math.round(2*margin+w.getLength()*scale);
    }

    private int calculateVRAMHeight(Wall w){
        return Math.round(3*margin+(w.getWidth()*scale)+(w.getHeight()*scale));
    }
    private void setVram(V_RAM vram){
        this.vram=vram;
    }

    public V_RAM getVram() {
        return vram;
    }
}
