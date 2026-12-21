package Graphics.Geometry;

import Graphics.Shared.RGB;
import Graphics.Shared.V_RAM;

/*
Třída pro vykreslování úseček
 */
public class VectorLines {
    //úsečka sklon do 45°
    private static void drawLineX(V_RAM vRam, int x1, int y1, int x2, int y2, RGB rgb ){
        if (x1 > x2) {
            int tempX = x1; x1 = x2; x2 = tempX;
            int tempY = y1; y1 = y2; y2 = tempY;
        }
        int dx = x2 - x1;
        int dy = y2 - y1;

        float a = (float) dy / (float) dx;
        float b = (float) y1-a*x1;

        vRam.setPixel(x1,y1,rgb.getARGB());
        for (int x = x1+1; x < x2; x++){
            int y=Math.round(a*x+b);
            vRam.setPixel(x,(int)(y+0.5),rgb.getARGB());
        }
        vRam.setPixel(x2,y2, rgb.getARGB());
    }
    //úsečka nad 45°
    private static void drawLineY (V_RAM vRam, int x1, int y1, int x2, int y2, RGB rgb){
        if (y1 > y2) {
            int tempX = x1; x1 = x2; x2 = tempX;
            int tempY = y1; y1 = y2; y2 = tempY;
        }
        int dx = x2 - x1;
        int dy = y2 - y1;

        float a = (float) dx / (float) dy;
        float b = (float) x1-a*y1;
        vRam.setPixel(x1,y1,rgb.getARGB());
        for (int y = y1+1; y < y2; y++){
            int x = Math.round(a*y+b);
            vRam.setPixel((int)(x+0.5),y,rgb.getARGB());
        }
        vRam.setPixel(x2,y2,rgb.getARGB());
    }
    //horizontální úsečka
    private static void drawLineH (V_RAM vRam, int x1, int y1, int x2, RGB rgb) {
        if (x1 > x2) {
            int tempX = x1; x1 = x2; x2 = tempX;
        }

        for (int x = x1; x < x2; x++){

            vRam.setPixel(x,y1,rgb.getARGB());
        }
    }
    //vertikální úsečka
    private static void drawLineV (V_RAM vRam, int x1, int y1, int y2, RGB rgb) {
        if (y1 > y2) {
            int tempY = y1; y1 = y2; y2 = tempY;
        }

        for (int y = y1; y < y2; y++){
            vRam.setPixel(x1,y,rgb.getARGB());
        }
    }
    // samostatný bod
    private static void drawPoint(V_RAM vRam, int x1, int y1, RGB rgb){
        vRam.setPixel(x1,y1,rgb.getARGB());
    }
    //využívá předchozí medody dle vypočtenédo sklonu
    public static void drawLine(V_RAM vRam, int x1, int y1, int x2, int y2, RGB rgb){

        int dx = x2 - x1;
        int dy = y2 - y1;

        if (dx == 0 && dy == 0){
            drawPoint(vRam,x1,y1,rgb);
        }

        if (dx==0){
            drawLineV(vRam,x1,y1,y2,rgb);
        }
        if (dy==0){
            drawLineH(vRam,x1,y1,x2,rgb);
        }
        if (Math.abs(dx)==Math.abs(dy)){
            drawLineX(vRam,x1,y1,x2,y2,rgb);
        }
        if (Math.abs(dx)>Math.abs(dy)){
            drawLineX(vRam,x1,y1,x2,y2,rgb);
        }
        if (Math.abs(dy)>Math.abs(dx)){
            drawLineY(vRam,x1,y1,x2,y2,rgb);
        }
    }
}
