package model;

public class Task {

	private int taskId;
    private int subId;
    private int tcatId;
    private int classId;
    private int scheduledBy;

    private String createdAt;
    private String deadline;
    private String startTime;
    private String subname;
    private String taskType;
    
    
	public int getTaskId() {
		return taskId;
	}
	
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	
	
	public int getSubId() {
		return subId;
	}
	
	public void setSubId(int subId) {
		this.subId = subId;
	}
	
	
	public int getTcatId() {
		return tcatId;
	}
	
	public void setTcatId(int tcatId) {
		this.tcatId = tcatId;
	}
	
	
	public int getClassId() {
		return classId;
	}
	
	public void setClassId(int classId) {
		this.classId = classId;
	}
	
	
	public int getScheduledBy() {
		return scheduledBy;
	}
	
	public void setScheduledBy(int scheduledBy) {
		this.scheduledBy = scheduledBy;
	}
	
	
	public String getCreatedAt() {
		return createdAt;
	}
	
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
	
	
	public String getDeadline() {
		return deadline;
	}
	
	public void setDeadline(String deadline) {
		this.deadline = deadline;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getSubname() {
		return subname;
	}

	public void setSubname(String subname) {
		this.subname = subname;
	}

	public String getTaskType() {
		return taskType;
	}

	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}
}
