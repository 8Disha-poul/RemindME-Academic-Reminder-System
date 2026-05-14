package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.TaskCategory;
import util.DBConnection;

public class TaskCategoryDAO {

	public List<TaskCategory> getAllCategories() {

	    List<TaskCategory> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM task_category";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {
	            TaskCategory t = new TaskCategory();

	            t.setTcatId(rs.getInt("tcatId"));
	            t.setTcatName(rs.getString("tcatName"));

	            list.add(t);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
}
