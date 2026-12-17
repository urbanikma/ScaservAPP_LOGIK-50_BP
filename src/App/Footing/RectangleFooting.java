package App.Footing;

import App.Shared.Row;
/*
Třída reprezentuje samotnou základovou patku skládá se ze 4 řad reálně,
pro výpočet provádíme pouze pro dvě jelikož u Obdelníku jsou rovnoběžne řady pouze zrcadlové
 */
public class RectangleFooting {
    private int length;
    private int width;
    private int height;

    private Row rowLength;
    private Row rowWidth;

    public RectangleFooting(int length, int width, int height){
        setLength(length);
        setHeight(height);
        setWidth(width);

        setRowLength(new Row(length, height));
        setRowWidth(new Row(width, height));
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }



    public void printForTest() {
        IO.println("Délka:");
        IO.println(getRowLength());
        IO.println("Šířka:");
        IO.println(getRowWidth());

    }

    public Row getRowLength() {
        return rowLength;
    }

    public void setRowLength(Row rowLength) {
        this.rowLength = rowLength;
    }

    public Row getRowWidth() {
        return rowWidth;
    }

    public void setRowWidth(Row rowWidth) {
        this.rowWidth = rowWidth;
    }
}
