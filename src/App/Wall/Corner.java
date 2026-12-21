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
    private Panel panel;
    private Panel panelUNI;
    private int compensation;
    private Wall wallPre;
    private Wall wallNext;

    public Corner(int width, int height) {
        setWallWidth1(width);
        setHeight(height);
        setPanel(calculatePanel(width,cornerComponentWidth));
        setPanelUNI(calculateUniPanel(width,cornerComponentWidth));
        setCompensation(calculateCompensation(width,cornerComponentWidth));
    }

    private Panel calculatePanel(int width, int componentDimension){
        int temp = width + componentDimension;
        return PanelManager.getClosestSmaller(temp, getHeight());
    }

    private Panel calculateUniPanel(int width, int componentDimension){
        if (width+componentDimension+PanelManager.getLargest(height).getWidth()+150 <= 750){
            return  PanelManager.getClosestSmaller(750, getHeight());
        } else {
            return  PanelManager.getClosestSmaller(900, getHeight());
        }

    }

    private int calculateCompensation(int width, int componentDimension){
        return width + componentDimension - panel.getLength();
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

    public Panel getPanel() {
        return panel;
    }

    public void setPanel(Panel panel) {
        this.panel = panel;
    }

    public Panel getPanelUNI() {
        return panelUNI;
    }
    public void setPanelUNI(Panel panelUNI) {
        this.panelUNI = panelUNI;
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
