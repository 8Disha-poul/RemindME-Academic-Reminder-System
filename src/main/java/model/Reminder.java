package model;

import java.sql.Timestamp;

public class Reminder {
	private int remId;
    private int studId;
    private int taskId;

    private String lastSentTime;
    private String nextSendTime;
    private String status;
    
    private String email;
    
    private String subjectName;
    private String taskType;
    
    private Timestamp deadline;
    
    
	public int getRemId() {
		return remId;
	}
	
	public void setRemId(int remId) {
		this.remId = remId;
	}
	
	
	public int getStudId() {
		return studId;
	}
	
	public void setStudId(int studId) {
		this.studId = studId;
	}
	
	
	public int getTaskId() {
		return taskId;
	}
	
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	
	
	public String getLastSentTime() {
		return lastSentTime;
	}
	
	public void setLastSentTime(String lastSentTime) {
		this.lastSentTime = lastSentTime;
	}
	
	
	public String getNextSendTime() {
		return nextSendTime;
	}
	
	public void setNextSendTime(String nextSendTime) {
		this.nextSendTime = nextSendTime;
	}
	
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getTaskType() {
		return taskType;
	}

	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}

	public Timestamp getDeadline() {
		return deadline;
	}

	public void setDeadline(Timestamp deadline) {
		this.deadline = deadline;
	}
}
