package codefiles;

import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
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
		
		// labels & fields and adding to panel
		// name label
		JLabel nameLabel = new JLabel("Name");
		nameLabel.setBounds(10,10,80,25);
		panel.add(nameLabel);
		
		//name field
		nameField = new JTextField();
		nameField.setBounds(100, 10, 160, 25);
		panel.add(nameField);
		
		// species label
		JLabel speciesLabel = new JLabel("Species");
		speciesLabel.setBounds(10, 40, 80, 25);
		panel.add(speciesLabel);
		
		//species field
		speciesField = new JTextField();
		speciesField.setBounds(100, 40, 160, 25);
		panel.add(speciesField);
		
		//age label
		JLabel ageLabel = new JLabel("Age");
		ageLabel.setBounds(10, 70, 80, 25);
		panel.add(ageLabel);
		
		//age field
		ageField = new JTextField();
		ageField.setBounds(100, 70, 160, 25);
		panel.add(ageField);
		
		//buttons
		// add button
		JButton addButton = new JButton("Add Animal");
		addButton.setBounds(10, 100, 120, 25);
		panel.add(addButton);
		
		//remove button
		JButton removeButton = new JButton("Remove Animal");
		removeButton.setBounds(140, 100, 120, 25);
		panel.add(removeButton);
		
		//display all animals button
		JButton displayButton = new JButton("Display");
		displayButton.setBounds(270, 100, 120, 25);
		panel.add(displayButton);
		
		// display area where animals will be shown
		DisplayArea = new JTextArea();
		DisplayArea.setBounds(10, 130, 360, 130);
		panel.add(DisplayArea);
		
		// listener for add Button that call addAnimal method
		addButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            addAnimal();
	        }
	    });
		// listener for remove Button that call removeAnimal method
		removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAnimal();
            }
        });
		
		// listener for display Button that call displayAnimal method
        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayAnimals();
            }
        });
		
		// adding panel on to the frame
		frame.add(panel);
		frame.setVisible(true);
		
		
	}
	
	//buttons handling methods
	// addAnimal will be called from addbutton Listener
	private void addAnimal() {
		//getting texts
		String name = nameField.getText();
		String species = speciesField.getText();
		int age = Integer.parseInt(ageField.getText());// we convert string to int
		
		// object animal creation
		Animal animal = new Animal(name, species, age);
		zooManager.addAnimal(animal);
		DisplayArea.setText("The animal added successfully");
	}
	
		//removeAnimal will be called from removeAnimalListener
	private void removeAnimal() {
		//get text here we need only the name to find the animal
		String name = nameField.getText();
		
		//searching for the animal from the list inside zooManager object
		for(Animal animal: zooManager.getAnimal()) {
			if(animal.getName().equals(name)) {
				zooManager.removeAnimal(animal);
				DisplayArea.setText("Animal Successfuly deleted");
				return;
			}
		}
		DisplayArea.setText("Animal not found");
	}
	
	// shows all animals from the list they are stored
	private void displayAnimals() {
        StringBuilder animalsList = new StringBuilder();
        for (Animal animal : zooManager.getAnimal()) {
            animalsList.append(animal).append("\n");
        }
        DisplayArea.setText(animalsList.toString());
    }
	
	
	public static void main(String[] args) {
		new ZooApp();

	}

}
