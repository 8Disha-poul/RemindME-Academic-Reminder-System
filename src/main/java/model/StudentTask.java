package model;

public class StudentTask {
	
	private int stId;
    private int taskId;
    private int studId;
    private String status;
    private String completedAt;
    
    private String startTime;
    private String deadline;
    private String subName;
    private String taskType;
    
    
	public int getStId() {
		return stId;
	}
	
	public void setStId(int stId) {
		this.stId = stId;
	}
	
	
	public int getTaskId() {
		return taskId;
	}
	
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	
	
	public int getStudId() {
		return studId;
	}
	
	public void setStudId(int studId) {
		this.studId = studId;
	}
	
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	public String getCompletedAt() {
		return completedAt;
	}
	
	public void setCompletedAt(String completedAt) {
		this.completedAt = completedAt;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getDeadline() {
		return deadline;
	}

	public void setDeadline(String deadline) {
		this.deadline = deadline;
	}

	public String getSubName() {
		return subName;
	}

	public void setSubName(String subName) {
		this.subName = subName;
	}

	public String getTaskType() {
		return taskType;
	}

	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}

}
