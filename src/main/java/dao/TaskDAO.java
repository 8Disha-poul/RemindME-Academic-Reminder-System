package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Task;
import util.DBConnection;

public class TaskDAO {
	
	public int insertTask(int subId, int tcatId, int classId,
            String deadline, int profId, String startTime) {

int taskId = 0;

try {
Connection con = DBConnection.getConnection();

String sql = "INSERT INTO task(subId, tcatId, classId, deadline, scheduledBy, startTime) VALUES (?, ?, ?, ?, ?, ?)";

PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

ps.setInt(1, subId);
ps.setInt(2, tcatId);
ps.setInt(3, classId);
ps.setString(4, deadline);
ps.setInt(5, profId);
ps.setString(6, startTime);

ps.executeUpdate();

ResultSet rs = ps.getGeneratedKeys();
if(rs.next()) taskId = rs.getInt(1);

} catch(Exception e) {
e.printStackTrace();
}

return taskId;
}
	
	public List<Task> getTasksByClassAndProfessor(int classId, int profId) {

	    List<Task> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql =
	            "SELECT t.*, sub.subName, tc.tcatName " +
	            "FROM task t " +
	            "JOIN subject sub ON t.subId = sub.subId " +
	            "JOIN task_category tc ON t.tcatId = tc.tcatId " +
	            "WHERE t.classId=? AND t.scheduledBy=? " +
	            "ORDER BY tc.tcatName"; // quiz first OR assignment first

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, classId);
	        pst.setInt(2, profId);

	        ResultSet rs = pst.executeQuery();

	        while(rs.next()) {
	            Task t = new Task();

	            t.setTaskId(rs.getInt("taskId"));
	            t.setStartTime(rs.getString("starttime"));
	            t.setDeadline(rs.getString("deadline"));
	            t.setSubname(rs.getString("subName"));
	            t.setTaskType(rs.getString("tcatName"));

	            list.add(t);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

}
