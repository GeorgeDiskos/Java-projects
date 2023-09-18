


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

        frame(){

           

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 800);
            frame.getContentPane().setBackground(new Color(50, 50, 50, ABORT) );
            frame.setVisible(true);

            textField.setBackground(new Color(25,25,25));
            textField.setForeground(new Color(25,255,0));
            textField.setFont(new Font("Ink Free ", Font.BOLD,75));
            textField.setHorizontalAlignment(JLabel.CENTER);
            textField.setText("Tic-Tac-Toe");
            textField.setOpaque(true);


            buttonsPanel.setLayout(new GridLayout(3,3));
            buttonsPanel.setBackground(new Color(150,150,150));

            ButtonListener bl = new ButtonListener();


            panel.setLayout(new BorderLayout());
            panel.setBounds(0,0,800,100);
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

            }

           
            
        }

        class ButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
          
        }
    }

    public void firstTurn() {
		if(random.nextInt(2) == 0){
            player1turn = true;
        }
	}
	
	public void check() {
		
	}
	
	public void xWins(int a, int b, int c) {
		
	}
	
	public void oWins(int a, int b, int c) {
		
	}

}
