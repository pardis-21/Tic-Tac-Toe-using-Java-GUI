import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * A class modelling a tic-tac-toe (noughts and crosses, Xs and Os) game.
 * This game implements the GUI aspects and the game can be played.
 * 
 * @author Lynn Marshall
 * @version November 8, 2012
 * 
 * @author Pardis Ehsani, 101300400
 * @version March 25th 2025
 * 
 * @author Pardis Ehsani, 101300400
 * @version April 1st 2025
 * 
 */

public class TicTacToe implements ActionListener
{
   public static final String EMPTY = " ";  // empty cell 
   // private String player;   // current player (PLAYER_X or PLAYER_O)

   // private String winner;   // winner: PLAYER_X, PLAYER_O, TIE, EMPTY = in progress

   // private int numFreeSquares; // number of squares still free
   
   private JFrame myJFrame;
   private JTextArea status; // text area to print game status
   
    // 3x3 interface representing the tictactoe board
   private JButton[][] board;
   
   private JPanel panel;
   
   //whether or not the current players turn (X) 
   private boolean currPlayer = true;
   
   /* creates new game */
   private JMenuItem newItem;
   
   /* The quit menu item */
   private JMenuItem quitItem;
   
   //checking to see when the game has been over or not 
   private boolean gameOver;
   
   /** 
    * Constructs a new Tic-Tac-Toe board and initializes the starting board
    */
   public TicTacToe(){
       myJFrame = new JFrame("TIC TAC TOE");
       myJFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      
       myJFrame.setSize(500, 600);
      
       //Start the game 
       status = new JTextArea("START GAME");
      
       //can not be changed
       status.setEditable(false);
      
       //placing where the writing will be
       JScrollPane myScrollPane = new JScrollPane(status);
       myScrollPane.setViewportView(status);
       //changing the font as requested by my feedb
       status.setFont(new Font("Times New Roman", Font.PLAIN, 20));
       myJFrame.add(myScrollPane, BorderLayout.SOUTH);
      
       panel = new JPanel();
       panel.setLayout(new GridLayout(3,3));
       myJFrame.add(panel, BorderLayout.CENTER);
      
       //creating a board of buttons 3x3
       board = new JButton[3][3];
       //method to create the buttons
       createButtons();
      
       //menu bar and its items
       JMenuBar menubar = new JMenuBar();
       myJFrame.setJMenuBar(menubar); // add menu bar to our frame

       JMenu fileMenu = new JMenu("Options"); // create a menu
       menubar.add(fileMenu); // and add to our menu bar

       newItem = new JMenuItem("New"); //creating the new button
       fileMenu.add(newItem); //starts a new game when it is clicked

       quitItem = new JMenuItem("Quit"); // create a menu item called "Quit"
       fileMenu.add(quitItem); // and add to our menu
      
       // listen for menu selections
       menu();
       gameOver = false;
       myJFrame.setVisible(true);
       myJFrame.setResizable(true);       
   }
   /**
    * Clears the board when it is called
    */
   private void clearBoard()
   {
      for (int i = 0; i < 3; i++) {
         for (int j = 0; j < 3; j++) {
            board[i][j].setVisible(true);
            //board[i][j].setEnabled(false);
            board[i][j].repaint();
         }
       }
   }
   /**
    * Returns true if filling the given square gives us a winner, and false
    * otherwise. It checks if the there is a vertical, horizontal or diagnal
    * win of the same player who won. If there is no winner, it returns false/
    * 
    * @return true if we have a winner, false otherwise
    */
   public boolean haveWinner() 
   {
       // unless at least 5 squares have been filled, we don't need to go any further
       // (the earliest we can have a winner is after player X's 3rd move).
       // Note: We don't need to check all rows, columns, and diagonals, only those
       // that contain the latest filled square.  We know that we have a winner 
       // if all 3 squares are the same, as they can't all be blank (as the latest
       // filled square is one of them).
       
       for (int i = 0; i < 3; i++) {
             
           // Check rows (-)
            if (!board[i][0].getText().equals("") &&
               board[i][0].getText().equals(board[i][1].getText()) &&
               board[i][1].getText().equals(board[i][2].getText())) {
               //board[i][i].setVisible(true);
               return true;
           }
           // Check columns (|)
           if (!board[0][i].getText().equals("") &&
               board[0][i].getText().equals(board[1][i].getText()) &&
               board[1][i].getText().equals(board[2][i].getText())) {
               return true;
           }
       }
       // Check diagonals to see if there is a winner, checks left to right (\)
       if (!board[0][0].getText().equals("") &&
           board[0][0].getText().equals(board[1][1].getText()) &&
           board[1][1].getText().equals(board[2][2].getText())) {
           return true;
       }
       //checks the other diagnol right to left
       if (!board[0][2].getText().equals("") &&
           board[0][2].getText().equals(board[1][1].getText()) &&
           board[1][1].getText().equals(board[2][0].getText())) {
           return true;
       }
       //if there is no other winner, it gives false (/)
       return false;
   }
   /**
    * resets the game by filling all the sqaures (board) with an empty string
    * and can then be clicked again
    */
   public void resetGame(){
       //starting the gameOver field because the game has been restarted
       gameOver = false;
       //emptying all the boxes in the board
       for (int i = 0; i < 3; i++){
           for (int j = 0; j < 3; j++){
           board[i][j].setText("");
           board[i][j].setEnabled(true);
           //when resetted, tell the player that its x's turn again
           // if (currPlayer){
               // status.setText("Player: " + "X's turn");
           // }
           // else {
           status.setText("Player: " + "X's turn");
           //return;
           }
       }
       currPlayer = true;
   }
   /**
    * Creating the buttons by filling in the board
    */
   public void createButtons(){
       for (int i = 0; i < 3; i++){
          for (int k = 0; k < 3; k++){
              board[i][k] = new JButton("");
              board[i][k].setFont(new Font("Times New Roman", Font.PLAIN, 50));
              board[i][k].addActionListener(this);
              panel.add(board[i][k]);
          }
      }
   }
   /**
    * 
    * Overides the actionPerformed method by when a button is clicked, 
    * determines what the game should do. This action listener is called when the user clicks on 
    * any of the GUI's buttons. 
    * 
    * @param e The event that is going to happen based on what was clicked
    * 
    */    
   @Override
   public void actionPerformed(ActionEvent e){
       //I am doing this instead because one of my feedbacks was that 
       // they didn't like the color of the buttons being grey so I changed it
       // I understand that setEnable is the one making the color of the buttons
       // more grey so I commented them out for myself
       if (gameOver){
           return;
       }
       JButton button = (JButton) e.getSource();
       for (int i = 0; i < 3; i++){
           for (int j = 0; j < 3; j++){
               if (board[i][j] == button && button.getText().equals("")){
                   button.setText(currPlayer ? "X" : "O");
                   //button.setEnabled(false);
                   if (haveWinner() == true){
                       status.setText("Congratulations! Player: " + (currPlayer ? "X" : "O") + " wins!!");
                       //button.setEnabled(false);
                       gameOver = true;
                       clearBoard();
                       //resetGame();
                   }
                   //could also write tie()
                   else if (tie() == true){
                       status.setText("It's a tie!!");
                       gameOver = true;
                   }
                   else {
                        currPlayer = !currPlayer;
                        status.setText("Player: " + (currPlayer ? "X" : "O") + "'s turn");
                   }
                }
           }
       }
       //checking which item was clicked and based on that, doing the corresponding action
       Object o = e.getSource();
       JMenuItem item = (JMenuItem)o;
       if (item == newItem) { // reset
           resetGame();
           //status.setText("Player: " + (currPlayer ? "X" : "O") + "'s turn");
           createButtons();
       }
       else if (item == quitItem) { // quit
           System.exit(0);
       }
    }
   /**
    * Creates the menu item with the two choices of either reseting the game
    * or creating a new game (actionlistener is being implemented here)
    */
   public void menu(){
      //creating a new game when clicked so its waiting for the event that the button is clicked
      newItem.addActionListener(new ActionListener(){
          public void actionPerformed(ActionEvent event){
              resetGame();
          }
      }
      );
      //quiting when clicked
      quitItem.addActionListener(new ActionListener() // create an anonymous inner class
      { // start of anonymous subclass of ActionListener
          // this allows us to put the code for this action here  
          public void actionPerformed(ActionEvent event)
          {
              System.exit(0); // quit
          }
        } // end of anonymous subclass
      ); // end of addActionListener parameter list and statement
        
      //creating new shortcuts that were required in the assignement, this was inspired by lab 11
      final int SHORTCUT_MASK = Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx(); // to save typing
      newItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, SHORTCUT_MASK));
      quitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, SHORTCUT_MASK));
   }
   /**
   * This method returns if the game is at a time when all of the squares have been filled
   *
   * @return a boolean if it is a tie (true) and false otherwise
   */
   public boolean tie(){
       boolean tie = true;
       for (int i = 0; i < 3; i++) {
           for (int j = 0; j < 3; j++) {
               if (board[i][j].getText().equals("")) {
                   tie = false;
                   break;
               }
           }
       }
       return tie;
   }  
}

