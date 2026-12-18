package App.Wall;

import App.Shared.Panel;
import App.Shared.PanelManager;

/*
Třida počítá komponenty pro Roh dvou kolmých stěn, stejné šířky, Třídy v balíku Wall Zatím nebyly více testovány než na úrovni unit testů
 */
public class Corner {
    private int wallWidth1;
    //private int wallWidth2; // preparation for connecting walls with different widths
    private int height;
    private final int cornerComponentWidth = 300; //set component dimension
    private Panel panel1;
    //private Panel panel2; // preparation for connecting walls with different widths
    private int compensation;
    private Wall wallPre;
    private Wall wallNext;

    public Corner(int width, int height) {
        setWallWidth1(width);
        setHeight(height);
        setPanel1(calculatePanel(width,cornerComponentWidth));
        setCompensation(calculateCompensation(width,cornerComponentWidth));
    }

    private Panel calculatePanel(int width, int componentDimension){
        int temp = width + componentDimension;
        return PanelManager.getClosestSmaller(temp, getHeight());
    }

    private int calculateCompensation(int width, int componentDimension){
        return width + componentDimension - panel1.getLength();
    }

    public int getWallWidth1() {
        return wallWidth1;
    }

    public void setWallWidth1(int wallWidth1) {
        this.wallWidth1 = wallWidth1;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getCornerComponentWidth() {
        return cornerComponentWidth;
    }

    public Panel getPanel1() {
        return panel1;
    }

    public void setPanel1(Panel panel1) {
        this.panel1 = panel1;
    }

    public int getCompensation() {
        return compensation;
    }

    public void setCompensation(int compensation) {
        this.compensation = compensation;
    }

    public Wall getWallPre() {
        return wallPre;
    }

    public void setWallPre(Wall wallPre) {
        this.wallPre = wallPre;
    }

    public Wall getWallNext() {
        return wallNext;
    }

    public void setWallNext(Wall wallNext) {
        wallNext.setCornerPre(this);
        this.wallNext = wallNext;
    }
}
