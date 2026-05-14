package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Professor;
import model.Student;
import util.DBConnection;

public class StudentDAO {
	
	public boolean addStudent(String name, String email, String phone, int classId, String password) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO student(studName, studEmail, phone, password, classId, isFirstLogin) VALUES (?, ?, ?, ?, ?, 1)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, phone);
	        ps.setString(4, password);
	        ps.setInt(5, classId);

	        int rows = ps.executeUpdate();

	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public List<Student> getStudentsByClass(int classId) {

	    List<Student> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT s.*, c.className FROM student s " +
	                     "JOIN class c ON s.classId = c.classId " +
	                     "WHERE s.classId=?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, classId);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {
	            Student s = new Student();

	            s.setStudId(rs.getInt("studId"));
	            s.setStudName(rs.getString("studName"));
	            s.setStudEmail(rs.getString("studEmail"));
	            s.setPhone(rs.getString("phone"));
	            s.setClassName(rs.getString("className"));
                
	            list.add(s);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean deleteStudent(int id) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM student WHERE studId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public Student getStudentById(int id) {

	    Student s = null;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM student WHERE studId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            s = new Student();

	            s.setStudId(rs.getInt("studId"));
	            s.setStudName(rs.getString("studName"));
	            s.setStudEmail(rs.getString("studEmail"));
	            s.setPhone(rs.getString("phone"));
	            s.setClassId(rs.getInt("classId"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return s;
	}
	
	
	public boolean updateStudent(int id, String name, String email,
            String phone, int classId) {

              boolean status = false;

                     try {
                        Connection con = DBConnection.getConnection();

                        String sql = "UPDATE student SET studName=?, studEmail=?, phone=?, classId=? WHERE studId=?";
                      PreparedStatement ps = con.prepareStatement(sql);

                     ps.setString(1, name);
                     ps.setString(2, email);
                     ps.setString(3, phone);
                     ps.setInt(4, classId);
                     ps.setInt(5, id);

                     int rows = ps.executeUpdate();

                    if(rows > 0) status = true;

                    } catch(Exception e) {
                       e.printStackTrace();
                      }

                   return status;
           }
	
	public void promoteStudents(int currentClassId, Integer nextClassId) {

	    try {
	        Connection con = DBConnection.getConnection();

	        if(nextClassId != null) {

	            String sql = "UPDATE student SET classId=? WHERE classId=?";
	            PreparedStatement pst = con.prepareStatement(sql);

	            pst.setInt(1, nextClassId);
	            pst.setInt(2, currentClassId);

	            pst.executeUpdate();

	        } else {

	            String sql = "DELETE FROM student WHERE classId=?";
	            PreparedStatement pst = con.prepareStatement(sql);

	            pst.setInt(1, currentClassId);

	            pst.executeUpdate();
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public Student getStudentByEmail(String email) {
	    Student s = null;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM student WHERE studEmail=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            s = new Student();

	            s.setStudId(rs.getInt("studId"));
	            s.setStudName(rs.getString("studName"));
	            s.setPassword(rs.getString("password"));
	            s.setIsFirstLogin(rs.getInt("isFirstLogin"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return s;
	}
	
	public boolean updatePassword(int id, String password) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "update student set password=?, isFirstLogin=0 where studId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, password);
	        ps.setInt(2, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public boolean updatePasswordByEmail(
	        String email,
	        String password) {

	    boolean status = false;

	    try {

	        Connection con =
	            DBConnection.getConnection();

	        String sql =
	            "update student set password=? where studEmail=?";

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setString(1, password);
	        ps.setString(2, email);

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public boolean checkEmail(String email) {

	    boolean status = false;

	    try {

	        Connection con =
	            DBConnection.getConnection();

	        String sql =
	            "select * from student where studEmail=?";

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        status = rs.next();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
}
