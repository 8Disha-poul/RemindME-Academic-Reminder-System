package model;

public class Professor {
	
	private int profId;
	private String profEmail;
	private String profName;
	private String password;
	private int deptId;
	private String deptName;
	private int isFirstLogin;

	public String getDeptName() {
	    return deptName;
	}

	public void setDeptName(String deptName) {
	    this.deptName = deptName;
	}
	
	
	public int getProfId() {
		return profId;
	}
	
	public void setProfId(int profId) {
		this.profId = profId;
	}
	
	
	public String getProfEmail() {
		return profEmail;
	}
	
	public void setProfEmail(String profEmail) {
		this.profEmail = profEmail;
	}
	
	
	public int getDeptId() {
		return deptId;
	}
	
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	
	
	public String getProfName() {
		return profName;
	}
	
	public void setProfName(String name) {
		this.profName = name;
	}
	
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	

	public int getIsFirstLogin() {
		return isFirstLogin;
	}

	public void setIsFirstLogin(int isFirstLogin) {
		this.isFirstLogin = isFirstLogin;
	}
	

}
