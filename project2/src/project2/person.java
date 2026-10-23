package project2;

public class person {
	private String name;
	private int age;
	
	
	public person(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	public void display() {
		System.out.println(this.name);
		System.out.println(this.age);
	}

	
	
	
}
