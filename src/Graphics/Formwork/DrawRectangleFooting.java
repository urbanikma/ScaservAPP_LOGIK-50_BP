package Graphics.Formwork;

import App.Footing.RectangleFooting;
import App.Shared.Panel;
import Graphics.Shared.V_RAM;

public class DrawRectangleFooting {
    private V_RAM vram;
    private float scale = 0.1F;
    private int margin = 50;

    public DrawRectangleFooting(int length, int width, int height) {
        RectangleFooting f = new RectangleFooting(length,width,height);
        setVram(drawFootingDocumentation(f));
    }

    private V_RAM drawFootingDocumentation(RectangleFooting f){
        V_RAM vram = new V_RAM(calculateVRAMWidth(f),calculateVRAMHeight(f));

        DrawPanelRow.drawPanelsFlorPlanH(vram,f.getRowLength(),margin,calculateMarginFlorPlan(f.getRowLength().getPanelsInRow().getFirst()),scale);
        DrawPanelRow.drawPanelsFlorPlanV(vram,f.getRowWidth(), calculateMarginFlorPlan(f.getRowLength().getPanelsInRow().getFirst()),margin,scale);
        DrawPanelRow.drawPanelsFlorPlanH(vram,f.getRowLength(),margin,calculateDistanceFlorPlan(f.getWidth()),scale);
        DrawPanelRow.drawPanelsFlorPlanV(vram,f.getRowWidth(),calculateDistanceFlorPlan(f.getLength()),margin,scale);
        DrawPanelRow.drawPanelsView(vram,f.getRowLength(),margin,calculateMarginForView(f),scale);

        return vram;
    }

    private int calculateMarginFlorPlan(Panel panel){
        return Math.round(margin-(panel.getWidth()*scale));
    }

    private int calculateDistanceFlorPlan(int distance){
        return Math.round(margin+distance*scale);
    }

    private int calculateMarginForView(RectangleFooting f){
        return Math.round((f.getWidth()*scale)+2*margin);
    }

    private int calculateVRAMWidth(RectangleFooting f){
        return Math.round(2*margin+f.getLength()*scale);
    }

    private int calculateVRAMHeight(RectangleFooting f){
        return Math.round(3*margin+(f.getWidth()*scale)+(f.getRowLength().getHeight()*scale));
    }

    private void setVram(V_RAM vram){
        this.vram=vram;
    }

    public V_RAM getVram() {
        return vram;
    }
}
