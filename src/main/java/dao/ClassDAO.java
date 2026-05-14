package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import java.util.List;

import model.ClassModel1;
import model.Professor;
import util.DBConnection;

public class ClassDAO {
	
	public boolean addClass(String name, int deptId) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "insert into class (className, deptId) VALUES (?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setInt(2, deptId);

	        int rows = ps.executeUpdate();

	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public List<ClassModel1> getAllClasses() {
	    List<ClassModel1> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT c.classId, c.className, d.name " +
	                     "FROM class c JOIN department d ON c.deptId = d.deptId";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {
	            ClassModel1 c = new ClassModel1();

	            c.setClassId(rs.getInt("classId"));
	            c.setClassName(rs.getString("className"));
	            c.setDeptName(rs.getString("name"));

	            list.add(c);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean deleteClass(int id) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "delete from class where ClassId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public ClassModel1 getClassById(int id) {
		ClassModel1 c = new ClassModel1();

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "select * from class where ClassId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            c.setClassId(rs.getInt("ClassId"));
	            c.setClassName(rs.getString("ClassName"));
	            
	            c.setDeptId(rs.getInt("deptId"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return c;
		
	}
	
	public boolean updateClass(int id, String name, int dId) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "update class set className=?, deptId=? where classId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        
	        ps.setInt(2, dId);
	        ps.setInt(3, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	
}
	
	
	public Integer getNextClassId(int currentClassId) {

	    Integer nextClassId = null;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql =
	        "SELECT c2.classId " +
	        "FROM class c1 " +
	        "JOIN class c2 ON c1.classLevel + 1 = c2.classLevel " +
	        "WHERE c1.classId=?";

	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setInt(1, currentClassId);

	        ResultSet rs = pst.executeQuery();

	        if(rs.next()) {
	            nextClassId = rs.getInt("classId");
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return nextClassId;
	}

}
