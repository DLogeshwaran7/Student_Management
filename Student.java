
public class Student {
    private String name;
    private int roll;
    private int mark;
    Student(String name,int roll,int mark){
    	this.name=name;
    	this.roll=roll;
    	this.mark=mark;
    }
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public int getMarks() {
		return mark;
	}
	public void setMarks(int marks) {
		this.mark = marks;
	}
    
	public void display() {
		System.out.println("Name    : "+this.name);
		System.out.println("Roll no : "+this.roll);
		System.out.println("Marks   : "+this.mark);
	}
	
	public void ubdateMark(int mark) {
		this.mark=mark;
	}
}
