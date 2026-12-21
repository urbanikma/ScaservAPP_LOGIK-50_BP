package Graphics.Geometry;

import Graphics.Shared.RGB;
import Graphics.Shared.V_RAM;

public class DimensionLines {
    private static final int lineOverlap = 10;
    private static final int distanceFromConstruction = 25;
    private static RGB color;

    public static void drawDimensionLine(V_RAM vram, int x, int y, int length){
        setColor(255,0,0);

        VectorLines.drawLine(vram,x-lineOverlap,y-distanceFromConstruction,x+length+lineOverlap,y-distanceFromConstruction,color);
        VectorLines.drawLine(vram, x, y-(distanceFromConstruction+lineOverlap),x,y,color);
        VectorLines.drawLine(vram, x+length, y-(distanceFromConstruction+lineOverlap),x+length,y,color);
        VectorLines.drawLine(vram, x-lineOverlap, y+lineOverlap-distanceFromConstruction, x+lineOverlap,y-lineOverlap-distanceFromConstruction,color);
        VectorLines.drawLine(vram, x-lineOverlap+length, y+lineOverlap-distanceFromConstruction, x+lineOverlap+length,y-lineOverlap-distanceFromConstruction,color);
    }
    private static void setColor(int r, int g, int b) {
        color= new RGB(r,g,b);
    }
}
