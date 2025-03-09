package codefiles;

public class Animal {
	
	private String name;
	private String Species;
	private int age;
	
	
	public Animal(String name, String species, int age) {
		super();
		this.name = name;
		Species = species;
		this.age = age;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getSpecies() {
		return Species;
	}


	public void setSpecies(String species) {
		Species = species;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	@Override
	public String toString() {
		return "Animal:\n"
				+ "   Name: " + name +"\n"  //\t is tab
				+ "   Spicies: " + Species +"\n" 
				+ "   Age: " + age +"\n";       
	}
	
	
	
}
