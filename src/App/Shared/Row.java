package App.Shared;

import java.util.ArrayList;

/*
Třida reprezentuje řadu sestavenou z jednotlivých panelů, pomocí své vnitřní logiky.
Praxe je taková že nejvíce se použijí panely šířky 900mm jelikož jich má firma fyzicky nejvíce.
vypočítá se posledný vhodný panel a zachová se případná tesařská kompenzace jelikož není možné vždy dodržet modul panelů 150mm
 */

public class Row {
    private int length;
    private int height;
    private ArrayList<Panel> panelsInRow;
    private int compensation;

    public Row(int length, int height) {
        setLength(length);
        setHeight(height);
        setPanelsInRow(new ArrayList<>());
        calculateRow(length);
    }
    public Row(Row row) {
        setLength(row.getLength());
        setHeight(row.getHeight());
        setPanelsInRow(row.getPanelsInRow());
        setCompensation(row.getCompensation());
    }
/*
metoda provádí samotný výpočet
 */
    private void calculateRow (int length) {
        int tempLength = length;
        Panel tempPanel = PanelManager.getLargestPanel(this.getHeight());

        while (tempLength > tempPanel.getLength()&& tempLength- tempPanel.getLength()>=300) {

            tempLength -= tempPanel.getLength();
            addPanel(tempPanel);
        }
        tempPanel = PanelManager.getClosestSmallerPanel(tempLength, this.getHeight());
        setCompensation(tempLength - tempPanel.getLength());
        getPanelsInRow().add(tempPanel);
    }

    private void addPanel (Panel panel) {
        getPanelsInRow().add(new Panel(panel));
    }

    public String toString() {
        String txt = "Rǎda: ";
        for (Panel p : getPanelsInRow()) {
            txt = txt + p.toString();
        }
        txt=txt+"Výdřeva: "+ getCompensation();
        return txt;
    }

    private void setLength(int length){
        this.length = length;
    }

    private void setHeight(int height){
        this.height = height;
    }

    public int getLength() {
        return length;
    }

    public int getHeight() {
        return height;
    }

    public ArrayList<Panel> getPanelsInRow() {
        return panelsInRow;
    }

    private void setPanelsInRow(ArrayList<Panel> panelsInRow) {
        this.panelsInRow = panelsInRow;
    }

    public int getCompensation() {
        return compensation;
    }

    private void setCompensation(int compensation) {
        this.compensation = compensation;
    }

    @Override
    public boolean equals(Object o){
        if (o == this){
            return true;
        } else if (!(o instanceof Row)) {
            return false;
        }
        else {
            return comparePanelArrayList(((Row) o).panelsInRow)&&compareCompensation(((Row) o).getCompensation());
        }
    }

    private boolean comparePanelArrayList(ArrayList<Panel> list){
        boolean result = true;
        for (int i=0; i< this.panelsInRow.toArray().length ; i++){
            if(!list.get(i).equals(panelsInRow.get(i))){
                result = false;
            }
        }
        return result;
    }

    private boolean compareCompensation(int compensation){
        return this.compensation == compensation;
    }
}
