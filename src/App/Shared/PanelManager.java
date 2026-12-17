package App.Shared;

import Graphics.RGB;

import java.util.HashSet;

/*
Třída je zatím víceméně testovací, drží jendotlive typy panelů, pravděpodobně budou v pozdějších verzích importovány z .csv souboru
 */

public class PanelManager {
    private static final HashSet<Panel> panels = new HashSet<>();

    private static void fillPanels() {
        /*
        App.Panely 1200
         */
        panels.add(new Panel(300,1200,100, new RGB(0,200,200)));
        panels.add(new Panel(450,1200,100, new RGB(0,200,0)));
        panels.add(new Panel(600,1200,100,new RGB(200,200,0)));
        panels.add(new Panel(750,1200,100,new RGB(200,0,200)));
        panels.add(new Panel(900,1200,100, new RGB(100,100,100)));
        /*
        App.Panely 1500
         */
        panels.add(new Panel(300,1500,100,new RGB(0,200,200)));
        panels.add(new Panel(450,1500,100,new RGB(0,200,0)));
        panels.add(new Panel(600,1500,100,new RGB(200,200,0)));
        panels.add(new Panel(750,1500,100,new RGB(200,0,200)));
        panels.add(new Panel(900,1500,100,new RGB(100,100,100)));
        /*
        App.Panely 2700
         */
        panels.add(new Panel(300,2700,100,new RGB(0,200,200)));
        panels.add(new Panel(450,2700,100,new RGB(0,200,0)));
        panels.add(new Panel(600,2700,100,new RGB(200,200,0)));
        panels.add(new Panel(750,2700,100,new RGB(200,0,200)));
        panels.add(new Panel(900,2700,100,new RGB(100,100,100)));
    }

    public static Panel getLargest(int height){
        if (panels.isEmpty()) {
            fillPanels();
        }
        Panel temp = null;
        for (Panel p : panels){
            if (temp == null && p.getHeight() == height) {
               temp = p;
            } else if (temp != null && temp.getLength() < p.getLength() && p.getHeight() == height) {
                temp = p;
            }
        }
        return temp;
    }
    public static Panel getClosestSmaller(int length, int height) {
        if (panels.isEmpty()) {
            fillPanels();
        }
        HashSet<Panel> tempPanels = new HashSet<>();
        for (Panel p : panels){
            if (p.getHeight()==height){
                tempPanels.add(p);
            }
        }

        Panel closestSmallerPanel = null;
        int diff = Integer.MAX_VALUE;

        for (Panel p : tempPanels){
            if (length - p.getLength()>=0 && length - p.getLength() < diff){
                diff = length - p.getLength();
                closestSmallerPanel = p;
            }
        }

        return closestSmallerPanel;
    }
}
