package Graphics.Geometry;

import Graphics.Shared.RGB;
import Graphics.Shared.V_RAM;

import java.io.IOException;

public class DimensionLines {
    private static final int lineOverlap = 10;
    private static final int distanceFromConstruction = 25;
    private static RGB color;

    public static void drawDimensionLine(V_RAM vram, int x, int y, int length, float scale) throws IOException {
        length = Math.round(length*scale);
        setColor(255,0,0);
        drawNumbers(vram,x+length/2,y-distanceFromConstruction-2,Math.round(length/scale));

        VectorLines.drawLine(vram,x-lineOverlap,y-distanceFromConstruction,x+length+lineOverlap,y-distanceFromConstruction,color);
        VectorLines.drawLine(vram, x, y-(distanceFromConstruction+lineOverlap),x,y,color);
        VectorLines.drawLine(vram, x+length, y-(distanceFromConstruction+lineOverlap),x+length,y,color);
        VectorLines.drawLine(vram, x-lineOverlap, y+lineOverlap-distanceFromConstruction, x+lineOverlap,y-lineOverlap-distanceFromConstruction,color);
        VectorLines.drawLine(vram, x-lineOverlap+length, y+lineOverlap-distanceFromConstruction, x+lineOverlap+length,y-lineOverlap-distanceFromConstruction,color);
    }

    private static void drawNumbers(V_RAM vram, int x, int y, int length) throws IOException {
        NumberRenderer renderer = new NumberRenderer("src_imgs/numbers.png");
        V_RAM numbers = renderer.render(Math.round(length));
        for (int i = 0; i < numbers.getWidth(); i++) {
            for (int j = 0; j < numbers.getHeight(); j++) {
                vram.setPixel(i+x, j+y-numbers.getHeight(), numbers.getPixel(i, j));
            }
        }
    }
    private static void setColor(int r, int g, int b) {
        color= new RGB(r,g,b);
    }
}
