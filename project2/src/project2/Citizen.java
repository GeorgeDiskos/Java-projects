package project2;

public class Citizen extends person{
	private int idNum;
	

	public Citizen(int age, String name, int idNum) {
		super(age, name);
		this.idNum = idNum;
	}


	public int getIdNum() {
		return idNum;
	}


	public void setIdNum(int idNum) {
		this.idNum = idNum;
	}
	
	@Override
	public void display(){
		super.display();
		System.out.println(this.idNum);
	}

	

}
