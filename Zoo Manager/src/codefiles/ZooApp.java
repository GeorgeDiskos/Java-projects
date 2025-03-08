package codefiles;

import java.awt.TextField;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ZooApp {
	
	private JFrame frame;
	private JPanel panel;
	private JTextField nameField;
	private JTextField speciesField;
	private JTextField ageField;
	private JTextArea DisplayArea;
	private ZooManager zooManager;
	
	
	public ZooApp() {
		zooManager = new ZooManager();
		
		frame = new JFrame("Zoo Managmer System");
		frame.setSize(600,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel = new JPanel();
		panel.setLayout(null);
		
		
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		new ZooApp();

	}

}
