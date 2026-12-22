package App.Shared;

import Graphics.Shared.RGB;
/*
Třída je reprezentací bednícího panelu s jeho potřebnými atributy
 */
public class Panel {
    private int length;
    private int height;
    private int width;
    private RGB rgb;

    public Panel (int length, int height, int width, RGB rgb) {
        setHeight(height);
        setLength(length);
        setWidth(width);
        setRGB(rgb);
    }
    public Panel (int length, int height, int width, int r, int g, int b) {
        setHeight(height);
        setLength(length);
        setWidth(width);
        setRgb(r, g, b);
    }
    public Panel (Panel panel){
         setHeight(panel.getHeight());
         setLength(panel.getLength());
         setWidth(panel.getWidth());
         this.rgb = panel.getRGB();
    }

    public int getHeight() {
        return height;
    }

    private void setHeight(int height) {
        this.height = height;
    }

    public int getLength() {
        return length;
    }

    private void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    private void setWidth(int width) {
        this.width = width;
    }

    public RGB getRGB(){
        return rgb;
    }

    private void setRGB(RGB rgb){
        this.rgb = rgb;
    }
    private void setRgb(int r, int g, int b){
        this.rgb = new RGB(r,g,b);
    }

    @Override
    public boolean equals(Object o){
        if (o == this) {
            return true;
        } else if (!(o instanceof Panel)) {
            return false;
        }
        else{
            return compareLength(((Panel) o).getLength()) && compareHeight(((Panel) o).getHeight()) && compareWidth(((Panel) o).getWidth());
        }
    }

    @Override
    public String toString(){
        return "[Panel: " + length + "x" + height+"]";
    }
    /*
    Comparing conditions for equals
     */
    private boolean compareLength(int length){
        return this.length == length;
    }
    private boolean compareHeight(int height){
        return this.height == height;
    }
    private boolean compareWidth(int width){
        return this.width == width;
    }
}
