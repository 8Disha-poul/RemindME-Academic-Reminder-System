package dao;

import java.sql.Connection;
import model.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.DBConnection;

public class ReminderDAO {

	public void createReminder(int studId, int taskId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO reminder(studId, taskId, nextSendTime, status) VALUES (?, ?, NOW(), 'active')";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, studId);
	        ps.setInt(2, taskId);

	        ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public List<Reminder> getPendingReminders() {

	    List<Reminder> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT r.*, s.studEmail, sub.subName, tc.tcatName, t.deadline\r\n"
	        		+ "FROM reminder r\r\n"
	        		+ "JOIN student s ON r.studId = s.studId\r\n"
	        		+ "LEFT JOIN task t ON r.taskId = t.taskId\r\n"
	        		+ "LEFT JOIN subject sub ON t.subId = sub.subId\r\n"
	        		+ "LEFT JOIN task_category tc ON t.tcatId = tc.tcatId\r\n"
	        		+ "WHERE r.status='active'";

	        PreparedStatement pst = con.prepareStatement(sql);
	        ResultSet rs = pst.executeQuery();

	        while(rs.next()) {
	            Reminder r = new Reminder();

	            r.setRemId(rs.getInt("remId"));
	            r.setTaskId(rs.getInt("taskId"));
	            r.setStudId(rs.getInt("studId"));
	            r.setEmail(rs.getString("studEmail"));
	            r.setSubjectName(rs.getString("subName"));
	            r.setTaskType(rs.getString("tcatName"));
	            r.setDeadline(rs.getTimestamp("deadline"));

	            list.add(r);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public void updateReminderTime(int remId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE reminder SET lastSentTime=NOW(),nextSendTime=DATE_ADD(NOW(), INTERVAL 1 HOUR) " +
	                     "WHERE remId=?";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, remId);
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
	                     "WHERE taskId=? AND studId=?";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, taskId);
	        pst.setInt(2, studId);

	        pst.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
}
