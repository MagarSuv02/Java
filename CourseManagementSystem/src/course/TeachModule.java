package course;

public class TeachModule {
	private String Module_ID;
	private String Course_Name;
	private String Module_Name;
	private String TeacherName;
	
	public TeachModule(String Module_ID, String Course_Name, String Module_Name,String TeacherName) {
		this.Module_ID=Module_ID;
		this.Course_Name=Course_Name;
		this.Module_Name=Module_Name;
		this.TeacherName=TeacherName;
	}
	public String getModule_ID(){
		return Module_ID;
	}

	public String getCourse_Name() {
		return Course_Name;
	}
	public String getModule_Name() {
		return Module_Name;
	}
	public String getTeacherName() {
		return TeacherName;
	}
}
