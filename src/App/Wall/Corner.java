package App.Wall;

import App.Shared.Panel;
import App.Shared.PanelManager;

/*
Třida počítá komponenty pro Roh dvou kolmých stěn, stejné šířky, Třídy v balíku Wall Zatím nebyly více testovány než na úrovni unit testů
 */
public class Corner {
    private int wallWidth;
    private int height;
    private final int cornerComponentWidth = 300; //set component dimension
    private Panel panel;
    private Panel panelUNI;
    private int compensation;
    private Wall wallPre;
    private Wall wallNext;

    public Corner(int width, int height) {
        setWallWidth(width);
        setHeight(height);
        setPanel(calculatePanel(width,cornerComponentWidth));
        setPanelUNI(calculateUniPanel(width,cornerComponentWidth));
        setCompensation(calculateCompensation(width,cornerComponentWidth));
    }
    public Corner(Corner corner) {
        setWallWidth(corner.wallWidth);
        setHeight(corner.height);
        setPanel(corner.panel);
        setPanelUNI(corner.panelUNI);
        setCompensation(corner.compensation);
    }

    private Panel calculatePanel(int width, int componentDimension){
        int temp = width + componentDimension;
        return PanelManager.getClosestSmallerPanel(temp, getHeight());
    }

    private Panel calculateUniPanel(int width, int componentDimension){
        if (width+componentDimension+PanelManager.getLargestPanel(height).getWidth()+150 <= 750){
            return  PanelManager.getClosestSmallerPanel(750, getHeight());
        } else {
            return  PanelManager.getClosestSmallerPanel(900, getHeight());
        }

    }

    private int calculateCompensation(int width, int componentDimension){
        return width + componentDimension - panel.getLength();
    }

    public int getWallWidth() {
        return wallWidth;
    }

    private void setWallWidth(int wallWidth) {
        this.wallWidth = wallWidth;
    }

    public int getHeight() {
        return height;
    }

    private void setHeight(int height) {
        this.height = height;
    }

    public int getCornerComponentWidth() {
        return cornerComponentWidth;
    }

    public Panel getPanel() {
        return panel;
    }

    private void setPanel(Panel panel) {
        this.panel = panel;
    }

    public Panel getPanelUNI() {
        return panelUNI;
    }

    private void setPanelUNI(Panel panelUNI) {
        this.panelUNI = panelUNI;
    }

    public int getCompensation() {
        return compensation;
    }

    private void setCompensation(int compensation) {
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
