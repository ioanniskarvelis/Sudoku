package ece326.hw3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;

public class GUI{
    JFrame sudokuClient;
    JButton button[], eraser, undo, rubik;
    Container mainContent;
    sudokuGrid sudoku;
    boolean mouseListeners;
    
    public GUI() {
        sudokuClient = new JFrame();
        sudokuClient.setSize(700, 700);
        sudokuClient.setTitle("Sudoku");
        sudokuClient.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        addMenu();
        
        mainContent = sudokuClient.getContentPane();                            //CONTENT PANE
        mainContent.setLayout(new BorderLayout(20,20));
        
        JPanel topPanel = new JPanel();                                         //TOP PANEL
        topPanel.setPreferredSize(new Dimension(10, 55));   
        mainContent.add(topPanel, BorderLayout.NORTH);
        mouseListeners = false;
        sudokuPanel();
        buttonPanel();
        
        sudokuClient.setVisible(true);
    }
    
    public void addMenu(){
        JMenuBar menuBar = new JMenuBar();                                      //MENU
        JMenu newGame = new JMenu("New Game");
        menuBar.add(newGame);
        
        JMenuItem easy = new JMenuItem("Easy");
        newGame.add(easy);
        
        JMenuItem intermediate = new JMenuItem("Intermediate");
        newGame.add(intermediate);
        
        JMenuItem expert = new JMenuItem("Expert");
        newGame.add(expert);
        
        sudokuClient.setJMenuBar(menuBar);
        
        easy.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                URL gameData = null;
                try{
                    gameData = new URL("http://gthanos.inf.uth.gr/~gthanos/sudoku/exec.php?difficulty=easy");
                    sudoku.readFromSource(gameData);
                    mouseListeners = true;
                    for(int i=0; i<9; i++){
                        button[i].setEnabled(true);
                    }
                    eraser.setEnabled(true);
                    rubik.setEnabled(true);
                    sudoku.solver();
                    for(int i=0; i<9; i++){
                        for(int j=0; j<9; j++){
                            System.out.print(sudoku.solvedSudoku[i][j]);
                            System.out.print("  ");
                        }
                        System.out.println();
                    }
                }
                catch(MalformedURLException ex){
                    System.out.println("Malformed URL"); 
                }
            }
        });
        intermediate.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                URL gameData = null;
                try{
                    gameData = new URL("http://gthanos.inf.uth.gr/~gthanos/sudoku/exec.php?difficulty=intermediate");
                    sudoku.readFromSource(gameData);
                    mouseListeners = true;
                    for(int i=0; i<9; i++){
                        button[i].setEnabled(true);
                    }
                    eraser.setEnabled(true);
                    rubik.setEnabled(true);
                    sudoku.solver();
                }
                catch(MalformedURLException ex){
                    System.out.println("Malformed URL"); 
                }
            }
        });
        expert.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                URL gameData = null;
                try{
                    gameData = new URL("http://gthanos.inf.uth.gr/~gthanos/sudoku/exec.php?difficulty=expert");
                    sudoku.readFromSource(gameData);
                    mouseListeners = true;
                    for(int i=0; i<9; i++){
                        button[i].setEnabled(true);
                    }
                    eraser.setEnabled(true);
                    rubik.setEnabled(true);
                    sudoku.solver();
                }
                catch(MalformedURLException ex){
                    System.out.println("Malformed URL"); 
                }
            }
        });
        
    }
    
    public void sudokuPanel(){
        JPanel parentPanel = new JPanel(new GridLayout(3, 3, 2, 2));            //MIDDLE PANEL
        JPanel[] childPanel = new JPanel[9];  
        sudoku = new sudokuGrid();
        for(int i=0; i<9; i++){
            childPanel[i] = new JPanel(new GridLayout(3,3,1,1));
            childPanel[i].setBackground(Color.WHITE);
            childPanel[i].setBorder(BorderFactory.createMatteBorder(0,0,2,2, new Color(126,126,126)));
            
            parentPanel.add(childPanel[i]);
            
        }
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(i < 3 && j < 3){
                    childPanel[0].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i < 3 && j >= 3 && j < 6){
                    childPanel[1].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i < 3 && j >= 6){
                    childPanel[2].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 3 && i < 6 && j < 3){
                    childPanel[3].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 3 && i < 6 && j >= 3 && j < 6){
                    childPanel[4].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 3 && i < 6 && j >= 6){
                    childPanel[5].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 6 && j < 3){
                    childPanel[6].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 6 && j >= 3 && j < 6){
                    childPanel[7].add(sudoku.sudokuGrid[i][j].cell);
                }
                if(i >= 6 && j >= 6){
                    childPanel[8].add(sudoku.sudokuGrid[i][j].cell);
                }
            }
        }
        mainContent.add(parentPanel, BorderLayout.CENTER);
        
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                sudoku.sudokuGrid[i][j].cell.addMouseListener(new MouseAdapter(){
                    public void mouseClicked(MouseEvent me){                    //choose MouseAdapter because i dont need to implement
                        if(mouseListeners){
                            me.getComponent().setFocusable(true);
                            me.getComponent().requestFocus();
                            removeActionListeners();
                            sudoku.markSameCells(me.getComponent());                    //all MouseListener's methods
                            me.getComponent().addKeyListener(new KeyAdapter(){
                                public void keyReleased(KeyEvent ke){
                                    sudokuCell tempCell = sudoku.findCell(me.getComponent());
                                    if(sudoku.markConstraintCells(tempCell, String.valueOf(ke.getKeyCode()-48)) == 0){
                                        undo newMove = new undo(sudoku.findRow(tempCell), sudoku.findColumn(tempCell), tempCell.cell.getText());
                                        tempCell.setCell(ke.getKeyCode());
                                        sudoku.undo.push(newMove);
                                        sudoku.emptyCells--;
                                        if(sudoku.emptyCells == 0){
                                           JDialog congrDialog = new JDialog(sudokuClient, "Congratulations!", true);
                                           congrDialog.add(new JLabel("You solved the puzzle successfully"));
                                           JButton close = new JButton("Close");
                                           congrDialog.setVisible(true);
                                           congrDialog.add(close);
                                           close.addActionListener(new ActionListener(){
                                                public void actionPerformed(ActionEvent ae){
                                                    congrDialog.setVisible(false);
                                                }
                                           });
                                        }
                                        
                                    }
                                    me.getComponent().setFocusable(false);
                                    
                                };
                                
                            });
                            for(int k=0; k<9; k++){
                                button[k].addActionListener(new ActionListener(){
                                    public void actionPerformed(ActionEvent ae){
                                        sudokuCell tempCell = sudoku.findCell(me.getComponent());
                                        if(tempCell.isGiven == false){
                                            if(sudoku.markConstraintCells(tempCell, ((JButton)ae.getSource()).getText()) == 0){
                                                undo newMove = new undo(sudoku.findRow(tempCell), sudoku.findColumn(tempCell), tempCell.cell.getText());
                                                tempCell.cell.setText(((JButton)ae.getSource()).getText());
                                                sudoku.undo.push(newMove);
                                                sudoku.emptyCells--;
                                                if(sudoku.emptyCells == 0){
                                                    JDialog congrDialog = new JDialog(sudokuClient, "Congratulations!", true);
                                                    congrDialog.add(new JLabel("You solved the puzzle successfully"));
                                                    JButton close = new JButton("Close");
                                                    congrDialog.add(close);
                                                    close.addActionListener(new ActionListener(){
                                                        public void actionPerformed(ActionEvent ae){
                                                            congrDialog.setVisible(false);
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                        removeActionListeners();
                                    }
                                });
                            }
                            eraser.addActionListener(new ActionListener(){
                                public void actionPerformed(ActionEvent ae){
                                    sudokuCell tempCell = sudoku.findCell(me.getComponent());
                                    if(tempCell.isGiven == false && !tempCell.isEmpty()){
                                        undo newMove = new undo(sudoku.findRow(tempCell), sudoku.findColumn(tempCell), tempCell.cell.getText());
                                        tempCell.cell.setText("");
                                        sudoku.undo.push(newMove);
                                        sudoku.emptyCells++;
                                        removeActionListeners();
                                    }
                                }
                            });
                            
                        }
                    }
                     
                });
            }
        }
    }
    
    
    public void removeActionListeners(){
        
        for(int i=0; i<9; i++){
            for( ActionListener al : button[i].getActionListeners() ) {
                button[i].removeActionListener( al );
            }
        }
        for( ActionListener al : eraser.getActionListeners() ) {
            eraser.removeActionListener( al );
        }
    }
    
    public void buttonPanel(){
        JPanel bottomPanel = new JPanel();                                      //BOTTOM PANEL
        bottomPanel.setPreferredSize(new Dimension(10, 100));
        mainContent.add(bottomPanel, BorderLayout.SOUTH);

        button = new JButton[9];
        for(int i=1; i<10; i++){
            button[i-1] = new JButton(String.valueOf(i));
            bottomPanel.add(button[i-1]);
        }
        
        ImageIcon icon1 = new ImageIcon("../homework3/eraser.png");
        Image image1 = icon1.getImage();
        image1 = image1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        icon1 = new ImageIcon(image1);
        eraser = new JButton(icon1);
        eraser.setPreferredSize(new JButton("*").getPreferredSize());
        bottomPanel.add(eraser);
        
        ImageIcon icon2 = new ImageIcon("../homework3/undo.png");
        Image image2 = icon2.getImage();
        image2 = image2.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        icon2 = new ImageIcon(image2);
        undo = new JButton(icon2);
        undo.setPreferredSize(new JButton("*").getPreferredSize());
        bottomPanel.add(undo);
        undo.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                if(!sudoku.undo.empty()){
                    int row = sudoku.undo.peek().row;
                    int col = sudoku.undo.peek().col;
                    sudoku.sudokuGrid[row][col].cell.setText(sudoku.undo.peek().num);
                    sudoku.undo.pop();
                }
            }
        });
        
        JCheckBox verify = new JCheckBox("Verify against solution");
        bottomPanel.add(verify);
        verify.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                if(ie.getStateChange() == 1){
                    for(int i=0; i<9; i++){
                        for(int j=0; j<9; j++){
                            if(!sudoku.sudokuGrid[i][j].cell.getText().isEmpty() &&
                                    sudoku.sudokuGrid[i][j].isGiven == false &&
                                    !sudoku.sudokuGrid[i][j].cell.getText().matches(String.valueOf(sudoku.solvedSudoku[i][j]))){
                                sudoku.sudokuGrid[i][j].cell.setBackground(new Color(100,150,200));
                            }
                        }
                    }
                }
                else{
                    for(int i=0; i<9; i++){
                        for(int j=0; j<9; j++){
                            if(sudoku.sudokuGrid[i][j].isGiven == false){
                                sudoku.sudokuGrid[i][j].cell.setBackground(new Color(255,255,255));
                            }
                        }
                    }
                }
            }
        });

        ImageIcon icon3 = new ImageIcon("../homework3/rubik.png");
        Image image3 = icon3.getImage();
        image3 = image3.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        icon3 = new ImageIcon(image3);
        rubik = new JButton(icon3);
        rubik.setPreferredSize(new JButton("*").getPreferredSize());
        bottomPanel.add(rubik);
        rubik.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                sudoku.printSolution();
                for(int i=0; i<9; i++){
                    button[i].setEnabled(false);
                }
                eraser.setEnabled(false);
                rubik.setEnabled(false);
            }
        });
    }
}
