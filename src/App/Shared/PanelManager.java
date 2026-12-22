package App.Shared;

import Graphics.Shared.RGB;

import java.util.HashMap;
import java.util.HashSet;

/*
Třída je zatím víceméně testovací, drží jendotlive typy panelů, pravděpodobně budou v pozdějších verzích importovány z .csv souboru
 */

public class PanelManager {
    private static final HashSet<Panel> panels = new HashSet<>();

    private static void fillPanels() {
        int lengths[] = {300,450,600,750,900};
        int heights[] = {1200,1500,2700};
        int width = 100;
        HashMap<Integer,RGB> colors = new HashMap<>();

        colors.put(300,new RGB(0,200,200));
        colors.put(450,new RGB(0,200,0));
        colors.put(600,new RGB(200,200,0));
        colors.put(750,new RGB(200,0,200));
        colors.put(900,new RGB(100,100,100));

        for (int i=0; i < lengths.length; i++){
            for (int j=0; j< heights.length; j++){
                panels.add(new Panel(lengths[i],heights[j],width,colors.get(lengths[i])));
            }
        }
    }

    public static Panel getLargestPanel(int height){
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
    public static Panel getClosestSmallerPanel(int length, int height) {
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
            if (length - p.getLength()>=0 && length - p.getLength() <= diff){
                diff = length - p.getLength();
                closestSmallerPanel = p;
            }
        }

        return closestSmallerPanel;
    }
}
