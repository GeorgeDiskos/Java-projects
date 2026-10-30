package project2;

public class Soldier extends person{
	private String asm;

	public Soldier(int age,String name,String asm) {
		super(age,name);
		this.asm = asm;		
	}

	public String getAsm() {
		return asm;
	}

	public void setAsm(String asm) {
		this.asm = asm;
	}

	
	
	

}
