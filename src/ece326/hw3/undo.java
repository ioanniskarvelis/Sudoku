package ece326.hw3;

public class undo {
    String num;
    int row;
    int col;
    
    public undo(int row, int col, String num){
        this.row = row;
        this.col = col;
        this.num = num;
    }
}
