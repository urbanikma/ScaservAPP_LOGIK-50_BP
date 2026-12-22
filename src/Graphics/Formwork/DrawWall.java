package Graphics.Formwork;

import App.Shared.Panel;
import App.Shared.Row;
import App.Wall.Corner;
import App.Wall.Wall;
import Graphics.Shared.V_RAM;
import Graphics.Geometry.DimensionLines;

import java.io.IOException;

public class DrawWall {
    private V_RAM vram;
    private float scale;
    private int margin;

    public DrawWall(Wall w, int x, int y, int margin, float scale) throws IOException {
        setScale(scale);
        setMargin(margin);
        w.setCornerNext(new Corner(w.getWidth(),w.getHeight()));
        w.getCornerNext().setWallNext(w);
        setVram(drawWallDocumentation(w,x,y));
    }

    private V_RAM drawWallDocumentation(Wall w,int x, int y) throws IOException {
        int actualX = x+scaleNumber(margin);
        int actualY = y+scaleNumber(margin);

        int viewX = x+scaleNumber(margin);
        int viewY;

        V_RAM vram = generateV_RAM(w);

        DimensionLines.drawDimensionLine(vram,actualX,actualY,w.getLength()+300,scale);
        drawWallH(vram, w,actualX,actualY);
        actualX += scaleNumber(w.getLength());

        DrawCorner.drawCorner(vram,w,actualX,actualY,scale);
        actualX += scaleNumber(w.getCornerNext().getCornerComponentWidth()+w.getCornerNext().getWallWidth());
        actualY += scaleNumber(w.getCornerNext().getCornerComponentWidth()+w.getCornerNext().getWallWidth());

        drawWallV(vram, w.getCornerNext().getWallNext(),actualX,actualY);
        actualY += scaleNumber(w.getCornerNext().getWallNext().getLength());
        viewY = actualY + scaleNumber(margin/2);
        drawWallView(vram,w,viewX,viewY);
        return vram;
    }
    private int scaleNumber(int i){
        return Math.round(i*scale);
    }

    private void drawWallH(V_RAM vram, Wall w, int x, int y){
        int topRowX = x;
        int topRowY = y+scaleNumber(-w.getRows().getFirst().getPanelsInRow().getFirst().getWidth());

        DrawPanelRow.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),topRowX,topRowY,scale);

        int bottomRowX = +x;
        int bottomRowY = y+ scaleNumber(w.getWidth());

        DrawPanelRow.drawPanelsFlorPlanH(vram,w.getRows().getFirst(),bottomRowX,bottomRowY,scale);
        
    }

    private void drawWallV(V_RAM vram, Wall w, int x, int y){
        int topRowX = x;
        int topRowY = y;

        DrawPanelRow.drawPanelsFlorPlanV(vram,w.getRows().getFirst(),topRowX,topRowY,scale);

        int bottomRowX = x+scaleNumber(-w.getWidth()-w.getRows().getFirst().getPanelsInRow().getFirst().getWidth());
        int bottomRowY = y;

        DrawPanelRow.drawPanelsFlorPlanV(vram,w.getRows().getFirst(),bottomRowX,bottomRowY,scale);
    }

    private void drawWallView(V_RAM vram, Wall w, int x, int y){

        for (Row r : w.getRows()) {
            DrawPanelRow.drawPanelsView(vram, r,x , y,scale);
            y += scaleNumber(r.getHeight());
        }
    }

    private V_RAM generateV_RAM(Wall w){
        int vramWidth;
        int vramHeight;

        if (w.getCornerNext()==null){
            vramWidth = calculateVRAMWidth(w);
            vramHeight = calculateVRAMHeightSimple(w);
        }
        else {
            vramWidth = calculateVRAMWidth(w);
            vramHeight = calculateVRAMHeightComplex(w);
        }
        return new V_RAM(vramWidth,vramHeight);
    }

    private int calculateVRAMWidth(Wall w){
        if (w.getCornerNext()==null){
            return scaleNumber(2*margin+w.getLength());
        }
        else  {
            return scaleNumber(2*margin+w.getLength())+scaleNumber(w.getCornerNext().getWallNext().getWidth()+w.getCornerNext().getCornerComponentWidth());
        }

    }

    private int calculateVRAMHeightSimple(Wall w){
        return scaleNumber(3*margin+w.getWidth())+scaleNumber(w.getHeight());
    }

    private int calculateVRAMHeightComplex(Wall w){
        return scaleNumber(3*margin+w.getCornerNext().getWallNext().getLength()+w.getHeight());
    }

    private void setVram(V_RAM vram){
        this.vram=vram;
    }

    public V_RAM getVram() {
        return vram;
    }

    private void setMargin(int margin) {
        this.margin = margin;
    }

    public int getMargin() {
        return margin;
    }

    private void setScale(float scale) {
        this.scale = scale;
    }

    private float getScale() {
        return scale;
    }
}
