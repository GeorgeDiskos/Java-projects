package iekjava;

public class person {
	
	private String name;
	private int age;
	
	
	public person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		if (age <= 18) {
			System.out.println("not adult yet");
		}
		this.age = age;
		System.out.println("Age saved");
		
	}
	
	public void fun1() {
		
	}
	
}

