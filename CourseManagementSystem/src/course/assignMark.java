package course;

public class assignMark {
	private String Student_ID;
	private String Student_Name;
	private int Marks;
	
	public assignMark(String Student_ID, String Student_Name, int Marks) {
		this.Student_ID=Student_ID;
		this.Student_Name=Student_Name;
		this.Marks=Marks;
	}
	public String getStudent_ID(){
		return Student_ID;
	}

	public String getStudent_Name() {
		return Student_Name;
	}
	public int getMarks() {
		return Marks;
	}
}
