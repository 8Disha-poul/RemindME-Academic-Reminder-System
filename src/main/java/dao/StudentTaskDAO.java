package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.StudentTask;
import util.DBConnection;

public class StudentTaskDAO {

	public void assignTask(int taskId, int studId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO student_task(taskId, studId) VALUES (?, ?)";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, taskId);
	        ps.setInt(2, studId);

	        ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void markCompleted(int taskId, int studId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE student_task " +
	                     "SET status='completed', completedAt=NOW() " +
	                     "WHERE taskId=? AND studId=?";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, taskId);
	        pst.setInt(2, studId);

	        pst.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void stopReminder(int taskId, int studId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE reminder " +
	                     "SET status='stopped' " +
	                     "WHERE taskId=? AND studId=? and status='active'";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, taskId);
	        pst.setInt(2, studId);

	        pst.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	

	public void markMissed(int taskId, int studId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE student_task " +
	                     "SET status='missed' " +
	                     "WHERE taskId=? AND studId=? AND status!='completed'";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, taskId);
	        pst.setInt(2, studId);

	        pst.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public List<StudentTask> getTasksByStudent(int studId) {

	    List<StudentTask> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql =
	        "SELECT st.status, st.completedAt, " +
	        "t.starttime, t.deadline, " +
	        "sub.subName, tc.tcatName " +
	        "FROM student_task st " +
	        "JOIN task t ON st.taskId = t.taskId " +
	        "JOIN subject sub ON t.subId = sub.subId " +
	        "JOIN task_category tc ON t.tcatId = tc.tcatId " +
	        "WHERE st.studId=?";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, studId);

	        ResultSet rs = pst.executeQuery();

	        while(rs.next()) {

	            StudentTask st = new StudentTask();

	            st.setStatus(rs.getString("status"));
	            st.setCompletedAt(rs.getString("completedAt"));
	            st.setStartTime(rs.getString("starttime"));
	            st.setDeadline(rs.getString("deadline"));
	            st.setSubName(rs.getString("subName"));
	            st.setTaskType(rs.getString("tcatName"));

	            list.add(st);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}
