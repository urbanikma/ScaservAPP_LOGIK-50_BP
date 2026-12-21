package App.ComponentCalculator;

import App.Shared.Row;
import App.Wall.Wall;

import java.util.ArrayList;

public class CalculateComponentForRow {
    ArrayList<Row> rows;
    ArrayList<Wall> listOfComponents;

    public CalculateComponentForRow(ArrayList<Row> rows){
        setRows(rows);
    }

    public ArrayList<Row> getRows(){
        return rows;
    }

    public void setRows(ArrayList<Row> rows){
        this.rows = rows;
    }

}
