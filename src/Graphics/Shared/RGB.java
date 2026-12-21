package Graphics.Shared;
/*
Třída pro práci s RGB
vychází ze třídy z frameworku pro Kurz XGALP
 */
public class RGB {

    /*
    RGB values in interval [0, 255]
     */

    public int R;
    public int G;
    public int B;

    public RGB(int r, int g, int b) {
        R = r;
        G = g;
        B = b;
    }

    public RGB(int argb){

        R = (argb >> 16) & 0xFF;
        G = (argb >> 8) & 0xFF;
        B = (argb) & 0xFF;
    }

    public int getARGB(){

        return 255 << 24 | (R & 0xFF) << 16 | (G & 0xFF) << 8 | (B & 0xFF);
    }

    @Override
    public String toString() {
        return "RGB{" +
                "R=" + R +
                ", G=" + G +
                ", B=" + B +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        RGB rgb = (RGB) o;

        if (R != rgb.R) return false;
        if (G != rgb.G) return false;
        return B == rgb.B;
    }

    @Override
    public int hashCode() {

        return getARGB();
    }
}
