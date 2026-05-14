package dao;

import java.util.*;
import model.Department;
import java.sql.*;
import util.DBConnection;

public class DepartmentDAO {
	
	public boolean addDepartment(String name) {
		
		boolean status=false;
		try {
			Connection con=DBConnection.getConnection();
			
			String query="insert into department(name)values(?)";
			
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,name);
			
			int row=pst.executeUpdate();
			
			if(row>0)status=true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public List<Department> getAllDepartments(){
		
		List<Department> deptlist=new ArrayList<>();
		
		try {
			
			Connection con=DBConnection.getConnection();
			
			String query="select * from department";
			
			PreparedStatement pst=con.prepareStatement(query);
			
			ResultSet rst=pst.executeQuery();
			
			while(rst.next()) {
				
				Department d=new Department();
				d.setDeptId(rst.getInt("deptId"));
				d.setName(rst.getString("name"));
				
				deptlist.add(d);
			}
			
			}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		return deptlist;
	}
	
	public boolean deleteDepartment(int id) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM department WHERE deptId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public boolean updateDepartment(int id, String name) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "update department set name=? where deptId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setInt(2, id);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}

}
