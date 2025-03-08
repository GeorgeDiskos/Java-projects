package codefiles;

import java.util.ArrayList;

public class ZooManager {
	private ArrayList<Animal> animals;
	
	
	
	public ZooManager(){
		animals  = new ArrayList<>();
	}
	
	public void addAnimal(Animal animal) {
		animals.add(animal);
	}
	
	public void removeAnimal(Animal animal) {
		animals.remove(animal);
	}
	
	public void displayAnimals() {
		for(Animal animal: animals) {
			System.out.println(animal);
		}
	}
	
	public ArrayList<Animal> getAnimal(){
		return animals;
	}
}
