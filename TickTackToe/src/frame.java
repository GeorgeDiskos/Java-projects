


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import java.awt.Container;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class frame  extends JFrame{
    
        Random random = new Random();
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        JPanel buttonsPanel = new JPanel();
        JLabel textField = new JLabel();
        JButton[] buttons = new JButton[9];
        boolean player1turn;
        JButton restart = new JButton("Restart");

        frame(){

           

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 800);
            frame.getContentPane().setBackground(new Color(50, 50, 50, ABORT) );
            frame.setVisible(true);

            textField.setBackground(new Color(25,25,25));
            textField.setForeground(new Color(25,255,0));
            textField.setFont(new Font("Ink Free ", Font.BOLD,60));
            textField.setHorizontalAlignment(JLabel.LEFT);
            textField.setText("Tic-Tac-Toe");
            textField.setOpaque(true);
           
           

            buttonsPanel.setLayout(new GridLayout(3,3));
            buttonsPanel.setBackground(new Color(150,150,150));

            ButtonListener bl = new ButtonListener();
            restart.addActionListener(bl);

            panel.setLayout(new BorderLayout());
            panel.setBounds(0,0,800,100);
            panel.add(restart,BorderLayout.EAST);
            panel.add(textField);
            frame.add(panel,BorderLayout.NORTH);
            frame.add(buttonsPanel);

           firstTurn();
            

            for(int i = 0 ; i < 9; i++){
                buttons[i] = new JButton();
                buttonsPanel.add(buttons[i]);
                buttons[i].setFont(new Font("MV Boli",Font.BOLD,120));
                buttons[i].setFocusable(false);
                buttons[i].addActionListener(bl);
                buttons[i].setBackground(Color.white);

            }

           
            
        }

        private void firstTurn() {
            try {
            Thread.sleep(2000);
        } catch (Exception e) {
            // TODO: handle exception
        }

		if(random.nextInt(2) == 0){
            player1turn = true;
            textField.setText("X Turn");
        }else {
             player1turn = false;
            textField.setText("O Turn");
        }
        }

        class ButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {

            for(int i = 0; i<9; i++){
                if(e.getSource()==buttons[i]){
                    if(player1turn){
                        if(buttons[i].getText()==""){
                            buttons[i].setForeground(new Color(255,0,0));
                            buttons[i].setText("X");
                            player1turn = false;
                            textField.setText("O Turn");
                            check();
                        }
                    }else {
                            if(buttons[i].getText()==""){
                            buttons[i].setForeground(new Color(0,0,255));
                            buttons[i].setText("O");
                            player1turn = true;
                            textField.setText("X Turn");
                            check();
                        }
                }
            }
          
        }if(e.getSource() == restart){
             for(int i = 0; i<9; i++){
                buttons[i].setText("");
                buttons[i].setBackground(Color.white);
             }
            firstTurn();
        }

    }

   
	
	public void check() {
		boolean flag = true;
        //X check
        if(
            (buttons[0].getText() == "X")&&
            (buttons[1].getText() == "X")&&
            (buttons[2].getText() == "X")
            
        ){
            xWins(0,1,2);
             flag = false;
        }

         if(
            (buttons[3].getText() == "X")&&
            (buttons[4].getText() == "X")&&
            (buttons[5].getText() == "X")
             
        ){
            xWins(3,4,5);
             flag = false;
        }

         if(
            (buttons[6].getText() == "X")&&
            (buttons[7].getText() == "X")&&
            (buttons[8].getText() == "X")
             
        ){
            xWins(6,7,8);
             flag = false;
        }

          if(
            (buttons[0].getText() == "X")&&
            (buttons[3].getText() == "X")&&
            (buttons[6].getText() == "X")

        ){
            xWins(0,3,6);
             flag = false;
        }

         if(
            (buttons[1].getText() == "X")&&
            (buttons[4].getText() == "X")&&
            (buttons[7].getText() == "X")

        ){
            xWins(1,4,7);
             flag = false;
        }

        if(
            (buttons[2].getText() == "X")&&
            (buttons[5].getText() == "X")&&
            (buttons[8].getText() == "X")

        ){
            xWins(2,5,8);
             flag = false;
        }

        if(
            (buttons[0].getText() == "X")&&
            (buttons[4].getText() == "X")&&
            (buttons[8].getText() == "X")

        ){
            xWins(0,4,8);
             flag = false;
        }

        if(
            (buttons[6].getText() == "X")&&
            (buttons[4].getText() == "X")&&
            (buttons[2].getText() == "X")

        ){
            xWins(6,4,2);
             flag = false;
        }

        //O check
         if(
            (buttons[0].getText() == "O")&&
            (buttons[1].getText() == "O")&&
            (buttons[2].getText() == "O")

        ){
            oWins(0,1,2);
             flag = false;
        }

        if(
            (buttons[3].getText() == "O")&&
            (buttons[4].getText() == "O")&&
            (buttons[5].getText() == "O")

        ){
            oWins(3,4,5);
             flag = false;
        }

         if(
            (buttons[6].getText() == "O")&&
            (buttons[7].getText() == "O")&&
            (buttons[8].getText() == "O")

        ){
            oWins(6,7,8);
             flag = false;
        }

         if(
            (buttons[0].getText() == "O")&&
            (buttons[3].getText() == "O")&&
            (buttons[6].getText() == "O")

        ){
            oWins(0,3,6);
             flag = false;
        }

        if(
            (buttons[1].getText() == "O")&&
            (buttons[4].getText() == "O")&&
            (buttons[7].getText() == "O")

        ){
            oWins(1,4,7);
             flag = false;
        }

        if(
            (buttons[2].getText() == "O")&&
            (buttons[5].getText() == "O")&&
            (buttons[8].getText() == "O")

        ){
            oWins(2,5,8);
             flag = false;
        }

       if(
            (buttons[0].getText() == "O")&&
            (buttons[4].getText() == "O")&&
            (buttons[8].getText() == "O")

        ){
            oWins(0,4,8);
             flag = false;
        }

       if(
            (buttons[6].getText() == "O")&&
            (buttons[4].getText() == "O")&&
            (buttons[2].getText() == "O")

        ){
            oWins(6,4,2);
             flag = false;
        }
        
        int counter = 0;
    
        for(int i=0; i<9; i++){
        if(buttons[i].getText() != "" && flag == true){
            counter +=1;

        }
       }
       if (counter == 9){
        draw();
       }
         

	}
	
	public void xWins(int a, int b, int c) {
		buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        textField.setText("X Wins");
	}
	
	public void oWins(int a, int b, int c) {
		buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        
	}

    public void draw(){
        textField.setText("Draw");
    }

  }
}