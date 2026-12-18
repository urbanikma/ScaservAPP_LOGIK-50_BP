package Graphics;

import App.Shared.Panel;
import App.Shared.Row;
import App.Wall.Corner;
import App.Wall.Wall;

public class DrawWall {
    private  V_RAM vram;
    private float scale = 0.1F;
    private int margin = 50;

    public DrawWall(int length,int height, int width){
        Wall w = new Wall(length, height, width);
        w.setCornerNext(new Corner(width,height));
        w.getCornerNext().setWallNext(w);
        setVram(drawWallDocumentation(w));
    }

    private V_RAM drawWallDocumentation(Wall w){
        //V_RAM vram = new V_RAM(calculateVRAMWidth(w),calculateVRAMHeight(w));
        //V_RAM vram = new V_RAM(calculateVRAMHeight(w),calculateVRAMWidth(w));
        V_RAM vram = new V_RAM(1000,1000);

        drawWallH(vram, w,0,0);
        drawWallV(vram, w.getCornerNext().getWallNext(),calculateWallXShift(w.getCornerNext().getWallNext()),calculateWallYShift(w.getCornerNext().getWallNext()));
        return vram;
    }

    private void drawWallH(V_RAM vram, Wall w, int x, int y){

        DrawPanels.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),x+margin,y+calculateMarginFlorPlan(w.getRows().getFirst().getPanelsInRow().getFirst()));
        DrawPanels.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),x+margin,y+calculateDistanceFlorPlan(w.getWidth()));

        int tempMarginForView = 0;

        for (Row r : w.getRows()) {
            DrawPanels.drawPanelsView(vram, r, margin, calculateMarginForView(w)+tempMarginForView);
            tempMarginForView = Math.round(r.getHeight()*scale);
        }
    }

    private void drawWallV(V_RAM vram, Wall w, int x, int y){
        DrawPanels.drawPanelsFlorPlanV(vram,w.getRows().getFirst(),x+calculateMarginFlorPlan(w.getRows().getFirst().getPanelsInRow().getFirst()),y+margin);
        DrawPanels.drawPanelsFlorPlanV(vram,w.getRows().getFirst(),x+calculateDistanceFlorPlan(w.getWidth()),y+margin);
    }

    private void drawCorner(V_RAM vram, Corner c){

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

    private int calculateWallXShift(Wall w){
        if(w.getCornerPre() == null){
            return 0;
        }
        else {
            return Math.round(w.getCornerPre().getCornerComponentWidth()*scale+w.getLength()*scale);
        }
    }
    private int calculateWallYShift(Wall w){
        if(w.getCornerPre() == null){
            return 0;
        }
        else {
            return Math.round(w.getCornerPre().getCornerComponentWidth()*scale+w.getCornerPre().getWallPre().getWidth()*scale);
        }
    }
    private void setVram(V_RAM vram){
        this.vram=vram;
    }

    public V_RAM getVram() {
        return vram;
    }
}
