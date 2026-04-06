package course;

public class Users {
	private int SN;
	private int Course_ID;
	private String Course_Name;
	private String Module_ID;
	private String Module_Name;
	private String Level;
	
	public Users(int SN,int Course_ID, String Course_Name,String Module_ID,String Module_Name,String Level) {
		this.SN=SN;
		this.Course_ID=Course_ID;
		this.Course_Name=Course_Name;
		this.Module_ID=Module_ID;
		this.Module_Name=Module_Name;
		this.Level=Level;
	}
	public int getSN() {
		return SN;
	}
	public int getCourse_ID(){
		return Course_ID;
	}
	public String getCourse_Name() {
		return Course_Name;
	}
	public String getModule_ID(){
		return Module_ID;
	}
	public String getModule_Name(){
		return Module_Name;
	}
	public String getLevel() {
		return Level;
	}
}
