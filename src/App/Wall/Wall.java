package App.Wall;

import App.Shared.Row;
import java.util.ArrayList;
/*
Třida počítá komponenty pro jednoduchou rovnou stěnu, Třídy v balíku Wall Zatím nebyly více testovány než na úrovni unit testů.
 */
public class Wall {
    private int length;
    private int height;
    private int width;
    private final int[] rowHeights;
    private final ArrayList<Row> rows;
    private Corner cornerPre;
    private Corner cornerNext;

    public Wall(int length,int height, int width) {
        rows = new ArrayList<>();
        setLength(length);
        setHeight(height);
        setWidth(width);
        rowHeights = decideRowHeights(height);
        generateWall();
    }

    private void generateWall(){
        for (int i=0; i < rowHeights.length; i++){
            rows.add(new Row(getLength(),rowHeights[i]));
        }
    }

    private int[] decideRowHeights(int height){
        return placeholderDecidingMethod(height);
    }
/*
horní metoda bude napojena na neuronovou síť, která bude vracet kolik a jaké výšky řady budou zpracovávány.
Dolní metoda je zatím pouze por účely testování. jednoduchá logiky pro určení počtu ŕad nad sebou.
 */
    public int getLength() {
        return length;
    }

    private void setLength(int length) {
        this.length = length;
    }

    public int getHeight() {
        return height;
    }

    private void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    private void setWidth(int width) {
        this.width = width;
    }

    public Corner getCornerPre() {
        return cornerPre;
    }

    public void setCornerPre(Corner cornerPre) {
        this.cornerPre = cornerPre;
    }

    public Corner getCornerNext() {
        return cornerNext;
    }

    public void setCornerNext(Corner cornerNext) {
        cornerNext.setWallPre(this);
        this.cornerNext = cornerNext;

    }

    public ArrayList<Row> getRows(){
        return rows;
    }

    public void printWall(){
        int i=1;
        for (Row r : rows){
            IO.println("Řada "+i+": ");
            IO.println(r);
        }
    }

    private int[] placeholderDecidingMethod(int height){
        int[] array = null;
        if (height == 2400){
            array = new int[2];
            for (int i=0;i < array.length;i++){
                array[i] = 1200;
            }
        } else if (height == 3000) {
            array = new int[2];
            for (int i=0;i < array.length;i++){
                array[i] = 1500;
            }
        } else if (height == 2700) {
            array = new int[2];
            array[0]=1500;
            array[1]=1200;
        }else if (height == 1500) {
            array = new int[1];
            array[0]=1500;
        }else if (height == 1200) {
            array = new int[1];
            array[0]=1200;
        }
        return array;
    }


}
