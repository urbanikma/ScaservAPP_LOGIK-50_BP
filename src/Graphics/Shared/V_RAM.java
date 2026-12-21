package Graphics.Shared;

import java.awt.image.BufferedImage;
/*
VRAM pro práci rastrovou grafikou
vychází ze třídy z frameworku pro Kurz XGALP
 */
public class V_RAM {

    private int width;
    private int height;
    private int[][] rawData;

    public V_RAM(int width, int height){

        this.width = width;
        this.height = height;
        rawData = new int[height][width];
        for(int y = 0; y < height; y++){
            for(int x = 0; x < width; x++){
                setPixel(x, y, 0,0,0);
            }
        }
    }

    public V_RAM (BufferedImage image){
        this.width = image.getWidth();
        this.height = image.getHeight();
        rawData = new int[this.height][this.width];

        for (int y = 0; y < this.height; y++){
            for (int x = 0; x < this.width; x++){
                rawData[y][x] = image.getRGB(x, y);
            }
        }
    }

    public V_RAM (V_RAM vram){
        this.width = vram.width;
        this.height = vram.height;
        rawData = new int[this.height][this.width];

        for (int y = 0; y < this.height; y++){
            for (int x = 0; x < this.width; x++){
                rawData[y][x] = vram.rawData[y][x];
            }
        }
    }

    public int getWidth(){

        return width;
    }

    public int getHeight(){

        return height;
    }

    public int getPixel(int x, int y){

        return rawData[y][x];
    }

    public void setPixel(int x, int y, int red, int green, int blue){
        if(y<this.height&&x<this.width&&x>=0&&y>=0){
            rawData[y][x] = 255 << 24 | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF);
        }
    }
    public void setPixel(int x, int y,int data){
        if(y<this.height&&x<this.width&&x>=0&&y>=0) {
            rawData[y][x] = data;
        }
    }

    public BufferedImage getImage(){

        int[] rgbArray = new int[width * height];
        int counter = 0;

        for(int y = 0; y < height; y++){
            for(int x = 0; x < width; x++){

                rgbArray[counter++] = rawData[y][x];
            }
        }

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        image.setRGB(0, 0, width, height, rgbArray, 0, width);

        return image;
    }
}
