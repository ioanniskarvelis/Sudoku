package ece326.hw3;

import java.awt.*;
import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.*;


public class sudokuGrid {
    sudokuCell[][] sudokuGrid;
    int[][] solvedSudoku;
    int emptyCells;
    Stack<undo> undo;
    
    public sudokuGrid(){
        sudokuGrid = new sudokuCell[9][9];
        solvedSudoku = new int[9][9];
        emptyCells = 0;
        undo = new Stack<undo>();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                this.sudokuGrid[i][j] = new sudokuCell();
            }
        }
    }
    
    public void readFromSource(URL gameData){
        try{
            BufferedReader inputStream = new BufferedReader(new InputStreamReader(gameData.openStream()) );
            String inputLine;
            int i=0;
            while(i < 9){
                inputLine = inputStream.readLine();
                for(int j=0; j<9; j++){
                    if(inputLine.charAt(j) != '.'){
                        this.sudokuGrid[i][j].cell.setText(String.valueOf(inputLine.charAt(j)));
                        this.sudokuGrid[i][j].isGiven = true;
                        this.sudokuGrid[i][j].cell.setBackground(new Color(229,229,229));
                        this.solvedSudoku[i][j] = Character.getNumericValue(inputLine.charAt(j));
                        
                    }
                    else{
                        this.sudokuGrid[i][j].cell.setText("");
                        this.sudokuGrid[i][j].isGiven = false;
                        this.sudokuGrid[i][j].cell.setBackground(new Color(255,255,255));
                        this.solvedSudoku[i][j] = 0;
                        this.emptyCells++;
                    }
                }
                System.out.println(inputLine);
                i++;
            }
            inputStream.close();
        }
        catch(IOException ex){
            System.out.println("Error while reading "+"from URL: "+gameData.toString());
            ex.printStackTrace();
        }
    }
    
    public void markSameCells(Component cellInFocus){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(((JLabel)cellInFocus).getText().matches(this.sudokuGrid[i][j].cell.getText()) && !this.sudokuGrid[i][j].isEmpty()){
                    this.sudokuGrid[i][j].cell.setBackground(new Color(255,255,200));
                }
                else if(this.sudokuGrid[i][j].isGiven == true){
                    this.sudokuGrid[i][j].cell.setBackground(new Color(229,229,229));
                }
                else{
                    this.sudokuGrid[i][j].cell.setBackground(new Color(255,255,255));
                }
            }
        }
        if(findCell(cellInFocus).isEmpty()){
            findCell(cellInFocus).cell.setBackground(new Color(255,255,200));
        }
    }
    public sudokuCell findColumnConstraint(int col, String num){
        
        for(int i=0; i<9; i++){
            if(num.matches(this.sudokuGrid[i][col].cell.getText())){
                return this.sudokuGrid[i][col];
            }
        }
        return null;
    }
    public boolean findColumnConstraint2(int col, int num){
        
        for(int i=0; i<9; i++){
            if(num == this.solvedSudoku[i][col]){
                return true;
            }
        }
        return false;
    }
    
    public sudokuCell findRowConstraint(int row, String num){
        for(int i=0; i<9; i++){
            if(num.matches(this.sudokuGrid[row][i].cell.getText())){
                return this.sudokuGrid[row][i];
            }
        }
        return null;
    }
    public boolean findRowConstraint2(int row, int num){
        for(int i=0; i<9; i++){
            if(num == this.solvedSudoku[row][i]){
                return true;
            }
        }
        return false;
    }
    public sudokuCell findSquareConstraint(int row, int col, String num){
        int squareRow = row - row % 3;
        int squareCol = col - col % 3;
        
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(num.matches(this.sudokuGrid[i+squareRow][j+squareCol].cell.getText())){
                    return this.sudokuGrid[i+squareRow][j+squareCol];
                }
            }
        }
        return null;
    }
    public boolean findSquareConstraint2(int row, int col, int num){
        int squareRow = row - row % 3;
        int squareCol = col - col % 3;
        
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(num == this.solvedSudoku[i+squareRow][j+squareCol]){
                    return true;
                }
            }
        }
        return false;
    }
    
    public int markConstraintCells(sudokuCell cellInFocus, String num){
        int row, col, collisions=0;
        row = findRow(cellInFocus);
        col = findColumn(cellInFocus);
        sudokuCell temp = null;
        
        temp = findRowConstraint(row, num);
        if(temp != null && !temp.equals(cellInFocus)){
            temp.cell.setBackground(new Color(255,0,0));
            collisions++;
        }
        
        temp = findColumnConstraint(col, num);
        if(temp != null && !temp.equals(cellInFocus)){
            temp.cell.setBackground(new Color(255,0,0));
            collisions++;
        }
        
        temp = findSquareConstraint(row, col, num);
        if(temp != null && !temp.equals(cellInFocus)){
            temp.cell.setBackground(new Color(255,0,0));
            collisions++;
        }
        
        return collisions;
        
    }
    public boolean solver(){
        int row=0, col=0;
        
        for(row=0; row<9; row++){
            for(col=0; col<9; col++){
                if(solvedSudoku[row][col] == 0){
                    break;
                }
            }
            if(col<9 && solvedSudoku[row][col] == 0){
                break;
            }
        }
        if(row == 9 && col == 9){
            return true;
        }
        for(int num=1; num<10; num++){
            if(!findRowConstraint2(row, num) && 
                    !findColumnConstraint2(col, num) && 
                    !findSquareConstraint2(row, col, num)){
                solvedSudoku[row][col] = num;
                if(solver()){
                    return true;
                }
            }
            solvedSudoku[row][col] = 0;
        }
        return false;
    }
    public void printSolution(){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(this.sudokuGrid[i][j].isGiven == false){
                    this.sudokuGrid[i][j].cell.setText(String.valueOf(this.solvedSudoku[i][j]));
                }
            }
        }
    }
    public sudokuCell findCell(Component cellToFind){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(((JLabel)cellToFind).equals(this.sudokuGrid[i][j].cell)){
                    return this.sudokuGrid[i][j];
                }
            }
        }
        return null;
    }
    public int findRow(sudokuCell cell){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(cell.cell.equals(this.sudokuGrid[i][j].cell)){
                    return i;
                }
            }
        }
        return 0;
    }
    public int findColumn(sudokuCell cell){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(cell.cell.equals(this.sudokuGrid[i][j].cell)){
                    return j;
                }
            }
        }
        return 0;
    }
}
