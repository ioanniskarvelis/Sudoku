package ece326.hw3;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class sudokuCell {
    JLabel cell;
    boolean isGiven;
    
    public sudokuCell(){
        cell = new JLabel("", SwingConstants.CENTER);
        cell.setBorder(BorderFactory.createLineBorder(new Color(192,212,230)));
        cell.setOpaque(true);
        cell.setBackground(new Color(255,255,255));
        isGiven = false;
    }
    public boolean isEmpty(){
        if(cell.getText().matches("")){
            return true;
        }
        else{
            return false;
        }
    }
    public void setCell(int num){
        if(this.isGiven == false){
            if(num == KeyEvent.VK_1){
                cell.setText("1");
            }
            if(num == KeyEvent.VK_2){
                cell.setText("2");
            }
            if(num == KeyEvent.VK_3){
                cell.setText("3");
            }
            if(num == KeyEvent.VK_4){
                cell.setText("4");
            }
            if(num == KeyEvent.VK_5){
                cell.setText("5");
            }
            if(num == KeyEvent.VK_6){
                cell.setText("6");
            }
            if(num == KeyEvent.VK_7){
                cell.setText("7");
            }
            if(num == KeyEvent.VK_8){
                cell.setText("8");
            }
            if(num == KeyEvent.VK_9){
                cell.setText("9");
            }
            if(num == KeyEvent.VK_BACK_SPACE || num == KeyEvent.VK_DELETE){
                cell.setText("");
            }
        }

    }
}
