package Graphics.Formwork;

import Graphics.Shared.RGB;
import Graphics.Shared.V_RAM;
import Graphics.Geometry.VectorLines;

/*
Zatím pouze zkušební třida pro vykreslování obdélníkového půdorysu
 */
public class DrawFlorPlan {
    public static V_RAM drawRectangleFooting(int length, int width){
        V_RAM vram = new V_RAM(600,600);
        VectorLines.drawLine(vram,100,100,100+length,100,new RGB(255,255,255));
        VectorLines.drawLine(vram,100,100+width,100+length,100+width,new RGB(255,255,255));
        VectorLines.drawLine(vram,100,100,100,100+width,new RGB(255,255,255));
        VectorLines.drawLine(vram,100+length,100,100+length,100+width,new RGB(255,255,255));
        return vram;
    }
}
